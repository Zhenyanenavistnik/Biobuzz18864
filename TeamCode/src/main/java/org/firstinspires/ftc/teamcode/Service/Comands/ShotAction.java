package org.firstinspires.ftc.teamcode.Service.Comands;

import static java.lang.Thread.sleep;

import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.ActionUtil.ActionPlus;

public class ShotAction extends ActionPlus {

    @Override
    public boolean actionRun(){
        RobotInfo.getInstance().gunModule.gunOn();
        if(timer.seconds()>=1){
            RobotInfo.getInstance().transferModule.servoOpen();
        }
        if(timer.seconds()>=3.5){
            RobotInfo.getInstance().transferModule.transferOn();
        }
        if(timer.seconds()>=6){
            RobotInfo.getInstance().transferModule.transferOff();
            RobotInfo.getInstance().transferModule.servoLock();
            RobotInfo.getInstance().gunModule.gunOff();
            return false;
        }
        return true;
    }
}
