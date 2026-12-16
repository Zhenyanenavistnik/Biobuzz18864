package org.firstinspires.ftc.teamcode.Config;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.Utils.PID.PidStatus;

@Config
public class StartConfig {
    public static class GunConfig {
        public PidStatus servoPid = new PidStatus(0.5,0,0.00,0,0,0,0);
        public double servoCenter = -0.1875;
        public double cof = 2.5;

        public PidStatus gunPid = new PidStatus(0.001,0,0,0.0002,0,0.35,0);

        public double motorMax = 3000;
        public double zDist = 1.725;//m
        public double radFlyWheal = 0.085;//m
        public double angelMin = Math.toRadians(45);
        public double angelMax = Math.toRadians(67);
    }
    public static GunConfig gunConfig = new GunConfig();

    public static class DriveTrainConfig {
        public double radPerSek = 7;
        public double turnKp = -2.4;
        public double turnKd = -0.2;
        public double minTurnPower = 0.01;
        public double maxLead = 0.5;
        public double forwardSlew = 5;
        public double horizontalSlew = 5;
    }
    public static DriveTrainConfig driveTrainConfig = new DriveTrainConfig();
}
