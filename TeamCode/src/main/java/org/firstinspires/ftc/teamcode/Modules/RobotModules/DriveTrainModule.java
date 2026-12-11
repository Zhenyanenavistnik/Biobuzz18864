package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.driveTrainConfig;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.Utils;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;

public class DriveTrainModule implements Module {

    DcMototPlus RF;
    DcMototPlus RB;
    DcMototPlus LF;
    DcMototPlus LB;

    private double targetAngleRad = 0;      // накопленный целевой угол
    private long lastTime = 0;
    private final double TURN_SPEED = Math.PI;

    public Pose target;

    @Override
    public void init() {
        RF = DevicePool.getInstance().RF;
        RB = DevicePool.getInstance().RB;
        LF = DevicePool.getInstance().LF;
        LB = DevicePool.getInstance().LB;

        lastTime = System.nanoTime();
    }

    @Override
    public void update() {

        target = RobotInfo.getInstance().vel;
        motorSet(target);
    }

    private void motorSet(double forward,double horizontal,double turn){

        long now = System.nanoTime();
        double dt = (now - lastTime) / 1e9;
        lastTime = now;
        if (dt > 0.1) dt = 0.1;

        double deadZone = 0.2;
        if (Math.abs(forward) < deadZone) forward = 0;
        if (Math.abs(horizontal) < deadZone) horizontal = 0;
        if (Math.abs(turn) < deadZone) turn = 0;

        RobotInfo.getInstance().targetPos.h += turn * driveTrainConfig.radPerSek * dt;

        RobotInfo.getInstance().targetPos.h = Utils.normalizeAngle(RobotInfo.getInstance().targetPos.h);

        double errorH = Utils.normalizeAngle(
                RobotInfo.getInstance().targetPos.h - RobotInfo.getInstance().robotPos.h);

        if(forward == 0 && horizontal == 0 && errorH < 0.05) {
            stopAll();
            return;
        }


        double newTurn = errorH * driveTrainConfig.turnKp;

        double del = Math.max(Math.abs(forward) + Math.abs(horizontal) + Math.abs(newTurn), 1);

        double LFpower = (forward + horizontal + newTurn)/del;
        double RFpower = (forward - horizontal - newTurn)/del;
        double LBpower = (forward - horizontal + newTurn)/del;
        double RBpower = (forward + horizontal - newTurn)/del;

        RF.setPower(RFpower);
        RB.setPower(RBpower);
        LF.setPower(LFpower);
        LB.setPower(LBpower);

    }

    private void motorSet(Pose pose){
        motorSet(pose.vector.y,pose.vector.x, pose.h);
    }

    private void stopAll(){
        RF.setPower(0);
        RB.setPower(0);
        LF.setPower(0);
        LB.setPower(0);
    }
}
