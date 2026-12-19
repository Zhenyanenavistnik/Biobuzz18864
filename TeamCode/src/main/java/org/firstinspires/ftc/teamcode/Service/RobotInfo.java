package org.firstinspires.ftc.teamcode.Service;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.DriveTrainModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.GunModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.Localizer;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.TransferModule;
import org.firstinspires.ftc.teamcode.Utils.ActionUtil.ActionPlus;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Vector2d;

import java.util.ArrayList;
import java.util.List;

public class RobotInfo {
    private static RobotInfo Instance = new RobotInfo();
    public static RobotInfo getInstance(){
        return Instance;
    }
    public static void resetRobotInfo(){Instance = new RobotInfo();}

    public List<ActionPlus> runningActions = new ArrayList<>();

    //               MODULES             //

    public GunModule gunModule;
    public DriveTrainModule driveTrainModule;
    public TransferModule transferModule;
    public Localizer localizerModule;


    //                POSES               //

    public Pose robotPos = new Pose(0,0,0);

    public Pose robotVel = new Pose(0,0,0);
    public Pose targetPos = new Pose(0,0,0);
    public Vector2d goalPose = new Vector2d(-0.3241,-0.416);
    public Pose startPose = new Pose(Math.toRadians(90),-0.7874,-1.619);//0.7874  1.619
    public Double gunAngle = Double.valueOf(0);
    public Pose vel = new Pose(0,0,0);

}
