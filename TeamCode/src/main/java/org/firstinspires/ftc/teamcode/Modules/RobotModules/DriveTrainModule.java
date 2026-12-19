package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.driveTrainConfig;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.SlewRateLimiter;
import org.firstinspires.ftc.teamcode.Utils.Utils;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;

public class DriveTrainModule implements Module {

    DcMototPlus RF;
    DcMototPlus RB;
    DcMototPlus LF;
    DcMototPlus LB;

    public double f;
    public double h;
    public double t;

    public double rf;
    public double rb;
    public double lb;
    public double lf;

    private long lastTime = 0;

    public Pose target;

    public SlewRateLimiter forwardSlew;
    public SlewRateLimiter horizintalSlew;

    @Override
    public void init() {
        RobotInfo.getInstance().driveTrainModule = this;
        RF = DevicePool.getInstance().RF;
        RB = DevicePool.getInstance().RB;
        LF = DevicePool.getInstance().LF;
        LB = DevicePool.getInstance().LB;

        lastTime = System.nanoTime();

        RobotInfo.getInstance().targetPos.h = RobotInfo.getInstance().startPose.h;
        RobotInfo.getInstance().robotPos.h = RobotInfo.getInstance().startPose.h;

        forwardSlew = new SlewRateLimiter(driveTrainConfig.forwardSlew);
        horizintalSlew = new SlewRateLimiter(driveTrainConfig.horizontalSlew);

    }

    @Override
    public void update() {

        target = RobotInfo.getInstance().vel;
        motorSet(target);
    }

    private void motorSet(double forward, double horizontal, double turn) {
        long now = System.nanoTime();
        double dt = (now - lastTime) / 1e9;
        lastTime = now;
        if (dt > 0.1) dt = 0.1;

        double deadZone = 0.1;
        if (Math.abs(forward) < deadZone) forward = 0;
        if (Math.abs(horizontal) < deadZone) horizontal = 0;
        if (Math.abs(turn) < deadZone) turn = 0;
        
        RobotInfo.getInstance().targetPos.h += turn * driveTrainConfig.radPerSek * dt;
        RobotInfo.getInstance().targetPos.h = Utils.normalizeAngle(RobotInfo.getInstance().targetPos.h);

        double curH = RobotInfo.getInstance().robotPos.h;
        double errorH = Utils.normalizeAngle(RobotInfo.getInstance().targetPos.h - curH);

        if (Math.abs(errorH) > driveTrainConfig.maxLead) {
            RobotInfo.getInstance().targetPos.h = Utils.normalizeAngle(
                    curH + Math.signum(errorH) * driveTrainConfig.maxLead);
            errorH = Utils.normalizeAngle(RobotInfo.getInstance().targetPos.h - curH);
        }

        forward = forwardSlew.calculate(forward);
        horizontal = horizintalSlew.calculate(horizontal);

        double newTurn = 0;
        double angleDeadband = Math.toRadians(1.0); // ~0.017 рад: если точность в пределах 1°, моторы отдыхают

        if (Math.abs(errorH) > angleDeadband) {
            double angularVel = RobotInfo.getInstance().robotVel.h;
            newTurn = (errorH * driveTrainConfig.turnKp) - (angularVel * driveTrainConfig.turnKd);

            if (Math.abs(newTurn) < driveTrainConfig.minTurnPower) {
                newTurn = Math.signum(newTurn) * driveTrainConfig.minTurnPower;
            }
        }

        newTurn = Math.max(-1.0, Math.min(1.0, newTurn));


        double maxLinear = Math.max(Math.abs(forward + horizontal), Math.abs(forward - horizontal));


        double availableForDrive = 1.0 - Math.abs(newTurn);


        if (maxLinear > availableForDrive && maxLinear > 0) {
            double scale = availableForDrive / maxLinear;
            forward *= scale;
            horizontal *= scale;
        }

        if (forward == 0 && horizontal == 0 && newTurn == 0) {
            stopAll();
            return;
        }

        double del = Math.max(Math.abs(forward) + Math.abs(horizontal) + Math.abs(newTurn), 1.0);

        double LFpower = (forward + horizontal + newTurn) / del;
        double RFpower = (forward - horizontal - newTurn) / del;
        double LBpower = (forward - horizontal + newTurn) / del;
        double RBpower = (forward + horizontal - newTurn) / del;

        RF.setPower(RFpower);
        RB.setPower(RBpower);
        LF.setPower(LFpower);
        LB.setPower(LBpower);

        f = forward;
        h = horizontal;
        t = newTurn;

        rb = RBpower;
        rf = RFpower;
        lb = LBpower;
        lf = LFpower;
    }

    private void motorSet(Pose pose){
        motorSet(pose.vector.x,pose.vector.y, pose.h);
    }

    private void stopAll(){
        RF.setPower(0);
        RB.setPower(0);
        LF.setPower(0);
        LB.setPower(0);

        forwardSlew.reset(0);
        horizintalSlew.reset(0);
    }
}
