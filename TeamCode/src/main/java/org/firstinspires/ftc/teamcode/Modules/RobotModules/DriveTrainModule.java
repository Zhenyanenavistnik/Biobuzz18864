package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.driveTrainConfig;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;

public class DriveTrainModule implements Module {

    DcMototPlus RF;
    DcMototPlus RB;
    DcMototPlus LF;
    DcMototPlus LB;

    private double lastLF = 0, lastRF = 0, lastLB = 0, lastRB = 0;

    private final double MAX_DELTA = 0.02;

    private double targetAngle = 0;
    private double curAngle;

    private double error;

    private double kp = 0;

    public Pose target;

    private boolean wasTurning = false;

    @Override
    public void init() {
        RF = DevicePool.getInstance().RF;
        RB = DevicePool.getInstance().RB;
        LF = DevicePool.getInstance().LF;
        LB = DevicePool.getInstance().LB;
    }

    @Override
    public void update() {
        curAngle = RobotInfo.getInstance().robotPos.h;
        target = RobotInfo.getInstance().vel;

        motorSet(target);
    }

    private void motorSet(double forward,double horizontal,double turn){

        double deadZone = 0.1;
        if (Math.abs(forward) < deadZone) forward = 0;
        if (Math.abs(horizontal) < deadZone) horizontal = 0;
        if (Math.abs(turn) < deadZone) turn = 0;
        double curAngle = RobotInfo.getInstance().robotPos.h;

        double turnVel = turn;

        if (Math.abs(turnVel) > driveTrainConfig.hSlip) {
            targetAngle = curAngle;
            wasTurning = true;
        } else {
            if (wasTurning) {
                targetAngle = curAngle;
                wasTurning = false;
            }
            double error = targetAngle - curAngle;
            while (error > Math.PI) error -= 2 * Math.PI;
            while (error < -Math.PI) error += 2 * Math.PI;
            double correction = Math.max(-0.3, Math.min(0.3, error * driveTrainConfig.hKp));
            turn += correction;
        }

        double del = Math.max(Math.abs(forward) + Math.abs(horizontal) + Math.abs(turn), 1);

        double LFpower = (forward + horizontal + turn)/del;
        double RFpower = (forward - horizontal - turn)/del;
        double LBpower = (forward - horizontal + turn)/del;
        double RBpower = (forward + horizontal - turn)/del;

        RFpower = slewLimit(RFpower,lastRF);
        RBpower = slewLimit(RBpower,lastRB);
        LFpower = slewLimit(LFpower,lastLF);
        LBpower = slewLimit(LBpower,lastLB);

        RF.setPower(RFpower);
        RB.setPower(RBpower);
        LF.setPower(LFpower);
        LB.setPower(LBpower);

        lastRF = RFpower;
        lastLB = LBpower;
        lastLF = LFpower;
        lastRB = RBpower;


    }

    private void motorSet(Pose pose){
        motorSet(pose.vector.x,pose.vector.y, pose.h);
    }

    private void stopAll(){
        RF.setPower(0);
        RB.setPower(0);
        LF.setPower(0);
        LB.setPower(0);
        lastLF = lastRF = lastLB = lastRB = 0;
    }

    private double slewLimit(double target, double current) {
        double delta = target - current;
        if (Math.abs(delta) > MAX_DELTA) {
            return current + Math.signum(delta) * MAX_DELTA;
        }
        return target;
    }
}
