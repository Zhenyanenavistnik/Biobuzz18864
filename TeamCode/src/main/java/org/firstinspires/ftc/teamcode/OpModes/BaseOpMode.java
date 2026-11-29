package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Service.RobotCommand;
import org.firstinspires.ftc.teamcode.Service.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class BaseOpMode extends LinearOpMode {

    protected final ExecutorService sequencePool = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "Sequence");
        t.setDaemon(true);
        return t;
    });

    protected RobotCommand robotCommand;
    protected Service service;
    private void initOpMode() {
        DevicePool.getInstance().init(hardwareMap);
    }
    protected void initConfig(){}
    protected void modulesReplace(){}
    protected void initRun(){}
    protected void lastRun(){}
    protected abstract void  loopRun();

    private void robotInit(){
        robotCommand = new RobotCommand();
        service = new Service();
        service.factoryInit();
        service.modulesInit();
    }
    private void robotLastRun(){
        sequencePool.shutdownNow();
    }


    @Override
    public void runOpMode() {
        initConfig();
        initOpMode();
        robotInit();
        modulesReplace();
        initRun();
        waitForStart();
        while (opModeIsActive()) {
            loopRun();
            service.update();
        }
        lastRun();
        robotLastRun();
    }
}
