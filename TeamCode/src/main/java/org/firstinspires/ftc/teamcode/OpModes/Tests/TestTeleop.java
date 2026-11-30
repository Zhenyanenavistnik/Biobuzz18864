package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;
import org.firstinspires.ftc.teamcode.Service.Comands.ShotAction;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;

import java.util.concurrent.Future;
@TeleOp(name = "TeleopTest", group = "Tests")
public class TestTeleop extends BaseOpMode {

    ShotAction shotAction = new ShotAction();
    @Override
    protected void initRun() {

    }

    @Override
    protected void loopRun() {
        if(gamepad1.aWasPressed()){
            RobotInfo.getInstance().runningActions.add(shotAction);
        }
        telemetry.addData("x",RobotInfo.getInstance().robotPos.vector.x);
        telemetry.addData("x",RobotInfo.getInstance().robotPos.vector.y);
        telemetry.addData("x",RobotInfo.getInstance().robotPos.h);
        telemetry.addData("angle",RobotInfo.getInstance().gunModule.servoAngle);
        telemetry.addData("pow",RobotInfo.getInstance().gunModule.pow);
        telemetry.addData("serv",RobotInfo.getInstance().gunModule.serv);
        telemetry.addData("servoAngle",RobotInfo.getInstance().gunModule.angle);
        telemetry.update();

    }
}
