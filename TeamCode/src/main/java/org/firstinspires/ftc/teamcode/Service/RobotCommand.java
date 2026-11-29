package org.firstinspires.ftc.teamcode.Service;

import static java.lang.Thread.sleep;

public class RobotCommand {
    public Runnable shot() throws InterruptedException {
        RobotInfo.getInstance().gunModule.gunOn();
        sleep(1000);
        RobotInfo.getInstance().transferModule.servoOpen();
        sleep(1000);
        RobotInfo.getInstance().transferModule.transferOn();
        sleep(4000);
        RobotInfo.getInstance().transferModule.transferOff();
        RobotInfo.getInstance().transferModule.servoLock();
        RobotInfo.getInstance().gunModule.gunOff();
        return null;
    }
    public void catchOn(){
        RobotInfo.getInstance().transferModule.transferOn();
        RobotInfo.getInstance().transferModule.catcherOn();
    }
    public void catchOff(){
        RobotInfo.getInstance().transferModule.transferOff();
        RobotInfo.getInstance().transferModule.catcherOff();
    }
}
