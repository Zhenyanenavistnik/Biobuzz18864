package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;

public class TransferModule implements Module {
    DcMototPlus transferMotor;
    DcMototPlus catherMotor;
    Servo transferServo;

    private double powT;
    private double powC;
    private double servoPos;

    private double shpatelPos;

    Servo shpatel;

    @Override
    public void init() {
        RobotInfo.getInstance().transferModule = this;
        transferMotor = DevicePool.getInstance().transferMotor;
        transferServo = DevicePool.getInstance().transferServo;
        catherMotor = DevicePool.getInstance().catcherMotor;
        shpatel = DevicePool.getInstance().shpatel;
    }

    @Override
    public void update() {
        transferServo.setPosition(servoPos);
        shpatel.setPosition(shpatelPos);
        transferMotor.setPower(powT);
        catherMotor.setPower(powC);
    }

    public void transferOn(){powT = 1;}
    public void transferOff(){powT = 0;}

    public void servoOpen(){servoPos = 1;}
    public void servoLock(){servoPos = 0;}

    public void catcherOn(){powC = 1;}
    public void catcherOff(){powC = 0;}

    public void shpatelOpen(){shpatelPos = 0;}

    public void shpatelClose(){shpatelPos = 1;}

}
