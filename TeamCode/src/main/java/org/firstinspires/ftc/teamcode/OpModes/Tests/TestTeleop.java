package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;
import org.firstinspires.ftc.teamcode.Service.Comands.ShotAction;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;

import java.util.concurrent.Future;
@TeleOp(name = "TeleopTest", group = "Tests")
public class TestTeleop extends BaseOpMode {

    ShotAction shotAction = new ShotAction();
    @Override
    protected void initRun() {
        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );
    }
    @Override
    protected void firstRun(){
        RobotInfo.getInstance().targetPos.h = RobotInfo.getInstance().robotPos.h;
    }

    @Override
    protected void loopRun() {
        if(gamepad1.xWasPressed()){
            RobotInfo.getInstance().runningActions.add(shotAction);
        }


        RobotInfo.getInstance().vel = new Pose(-gamepad1.right_stick_x,-gamepad1.left_stick_y,gamepad1.left_stick_x);

        if(gamepad1.aWasPressed()){
            RobotInfo.getInstance().transferModule.transferOn();
            RobotInfo.getInstance().transferModule.catcherOn();
        }

        if(gamepad1.left_trigger_pressed){
            RobotInfo.getInstance().transferModule.shpatelClose();
        }
        if(gamepad1.right_trigger_pressed){
            RobotInfo.getInstance().transferModule.shpatelOpen();
        }

        if(gamepad1.bWasPressed()){
            RobotInfo.getInstance().transferModule.transferOff();
            RobotInfo.getInstance().transferModule.catcherOff();
        }
        /*
        telemetry.addData("gmH",RobotInfo.getInstance().vel.h);
        telemetry.addData("gmX",RobotInfo.getInstance().vel.vector.x);
        telemetry.addData("gmY",RobotInfo.getInstance().vel.vector.y);

        telemetry.addData("x",RobotInfo.getInstance().robotPos.vector.x);
        telemetry.addData("x",RobotInfo.getInstance().robotPos.vector.y);
        telemetry.addData("x",RobotInfo.getInstance().robotPos.h);
        //telemetry.addData("angle",RobotInfo.getInstance().gunModule.servoAngle);
        telemetry.addData("pow",RobotInfo.getInstance().gunModule.pow);
        telemetry.addData("power",RobotInfo.getInstance().gunModule.power);
        telemetry.addData("serv",RobotInfo.getInstance().gunModule.serv);
        telemetry.addData("servoAngle",RobotInfo.getInstance().gunModule.angle);

        telemetry.addData("f",RobotInfo.getInstance().driveTrainModule.f);
        telemetry.addData("h",RobotInfo.getInstance().driveTrainModule.h);
        telemetry.addData("t",RobotInfo.getInstance().driveTrainModule.t);

        telemetry.addData("rf",RobotInfo.getInstance().driveTrainModule.rf);
        telemetry.addData("rb",RobotInfo.getInstance().driveTrainModule.rb);
        telemetry.addData("lb",RobotInfo.getInstance().driveTrainModule.lb);
        telemetry.addData("lf",RobotInfo.getInstance().driveTrainModule.lf);

        telemetry.addData("targetVel",3500);
        telemetry.addData("CurVel",RobotInfo.getInstance().gunModule.vels);

        telemetry.addData("CrrPower",RobotInfo.getInstance().gunModule.power);

        telemetry.addData("gunAngle",RobotInfo.getInstance().gunModule.angle);

         */

        telemetry.addData("x",RobotInfo.getInstance().robotPos.vector.x);
        telemetry.addData("y",RobotInfo.getInstance().robotPos.vector.y);
        telemetry.addData("h",RobotInfo.getInstance().robotPos.h);

        telemetry.addData("gunAngle",RobotInfo.getInstance().gunModule.angle);


        telemetry.update();

    }
}
