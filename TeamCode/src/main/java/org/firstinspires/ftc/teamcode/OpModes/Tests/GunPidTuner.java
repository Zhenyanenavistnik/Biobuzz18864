package org.firstinspires.ftc.teamcode.OpModes.Tests;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.gunConfig;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;
import org.firstinspires.ftc.teamcode.Utils.PID.Pid;

@TeleOp(name = "GunPidTuner", group = "Tests")
public class GunPidTuner extends BaseOpMode {

    DcMototPlus motor;
    Pid pid;
    double pow;
    private long lastNanos;
    private double lastPos;

    double tick = 28;

    double targetVel;

    private final double[] posHist = new double[5];
    private final long[] timeHist = new long[5];
    private int histIdx = 0;
    private boolean histFilled = false;

    @Override
    protected void initRun() {
        pid = new Pid(gunConfig.gunPid);
        motor =DevicePool.getInstance().gunMotorP;

        for (int i = 0; i < 5; i++) {
            posHist[i] = motor.getPosition();
            timeHist[i] = System.nanoTime();
        }
    }

    @Override
    protected void loopRun() {

        if(gamepad1.aWasPressed()){
            targetVel +=250;
        }
        if(gamepad1.bWasPressed()){
            targetVel -=250;
        }

        long now = System.nanoTime();
        double dTime = (now - lastNanos) / 1_000_000_000.0;
        lastNanos = now;

        double pos = motor.getPosition();
        double deltaTicks = pos - lastPos;
        lastPos = pos;

        //double vel = (deltaTicks / tick) / dTime * 60.0;

        double oldPos = posHist[histIdx];
        long oldTime = timeHist[histIdx];

        posHist[histIdx] = pos;
        timeHist[histIdx] = now;
        histIdx = (histIdx + 1) % 5;
        if (histIdx == 0) histFilled = true;

        double vel = 0;
        double dTimeWindow = (now - oldTime) / 1_000_000_000.0;
        if (dTimeWindow > 1e-6) {
            vel = ((pos - oldPos) / tick) / dTimeWindow * 60.0;
        }

        pid.setTarget(targetVel);
        pid.setPos(vel);
        pid.update();

        pow = -pid.getU();



        telemetry.addData("pos",motor.getPosition());
        telemetry.addData("pid",pow);
        telemetry.addData("vel",vel);
        telemetry.addData("targetVel",targetVel);
        telemetry.addData("deltaTicks", deltaTicks);
        telemetry.addData("dTime_ms", dTime * 1000.0);
        telemetry.addData("err", targetVel - vel);

        motor.setPower(pow);

        telemetry.update();
    }
}
