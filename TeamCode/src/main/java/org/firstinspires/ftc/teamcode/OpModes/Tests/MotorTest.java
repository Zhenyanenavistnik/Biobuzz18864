package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;

@TeleOp(name = "MotorTest", group = "Tests")
public class MotorTest extends BaseOpMode {

    DcMototPlus motor;

    DcMototPlus motorPow;

    double max = 0;

    double tick = 384.5;

    private long lastNanos;

    private double lastPos;

    int counter = 0;

    double poses = 0;
    double time = 0;

    @Override
    protected void initRun() {
        motor = DevicePool.getInstance().LB;
        motorPow = DevicePool.getInstance().RB;
    }

    @Override
    protected void loopRun() {
        if(gamepad1.aWasPressed()){
            motorPow.setPower(0.3);
            time = 0;
        }
        if(gamepad1.bWasPressed()){
            motorPow.setPower(0);

        }

        long now = System.nanoTime();
        double dTime = (now - lastNanos) / 1_000_000_000.0;
        lastNanos = now;

        double pos = -motor.getPosition();
        double deltaTicks = pos - lastPos;
        lastPos = pos;

        poses += deltaTicks;

        time += dTime;

        double vel = (deltaTicks / tick) / dTime * 60.0;

        if(counter >= 10){
            max =  Math.max(max,vel);
        }else{
            counter++;
        }

        telemetry.addData("newVel", poses/tick/time*60);
        telemetry.addData("pos",motor.getPosition());
        telemetry.addData("vel",vel);
        telemetry.addData("max",max);
        telemetry.update();
    }
}
