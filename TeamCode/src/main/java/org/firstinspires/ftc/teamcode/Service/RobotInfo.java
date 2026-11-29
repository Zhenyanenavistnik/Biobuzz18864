package org.firstinspires.ftc.teamcode.Service;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.GunModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.TransferModule;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Vector2d;

public class RobotInfo {
    private static RobotInfo Instance = new RobotInfo();
    public static RobotInfo getInstance(){
        return Instance;
    }
    public static void resetRobotInfo(){Instance = new RobotInfo();}

    //               MODULES             //

    public GunModule gunModule;
    public Module driveTrainModule;
    public TransferModule transferModule;
    public Module localizerModule;


    //                POSES               //

    public Pose robotPos;
    public Pose targetPos;
    public Vector2d goalPose;
    public Pose startPose = new Pose(0,0,0);
    public Double gunAngle;
}
