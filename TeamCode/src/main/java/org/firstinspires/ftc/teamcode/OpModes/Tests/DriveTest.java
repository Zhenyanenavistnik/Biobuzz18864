package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;

@TeleOp(name = "DriveTest", group = "Tests")
public class DriveTest extends BaseOpMode {

    DcMototPlus RF;
    DcMototPlus RB;
    DcMototPlus LB;
    DcMototPlus LF;


    @Override
    protected void initRun() {
        RF = DevicePool.getInstance().RF;
        RB = DevicePool.getInstance().RB;
        LF = DevicePool.getInstance().LF;
        LB = DevicePool.getInstance().LB;
    }

    @Override
    protected void loopRun() {
        if(gamepad1.aWasPressed()){
            LB.setPower(1);

        }
        if(gamepad1.bWasPressed()){
            RB.setPower(1);

        }
        if(gamepad1.xWasPressed()){
            LF.setPower(1);

        }
        if(gamepad1.yWasPressed()){
            RF.setPower(1);

        }
        if(gamepad1.dpadDownWasPressed()){
            RF.setPower(0);
            RB.setPower(0);
            LF.setPower(0);
            LB.setPower(0);

        }
    }
}