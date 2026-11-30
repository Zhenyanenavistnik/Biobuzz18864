package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.ActionUtil.ActionPlus;

import java.util.ArrayList;
import java.util.List;

public class ActionModule implements Module {

    public List<ActionPlus> runningActions;

    public void init() {
        runningActions = RobotInfo.getInstance().runningActions;
    }

    @Override
    public void update() {
        List<ActionPlus> newActions = new ArrayList<>();
        TelemetryPacket packet = new TelemetryPacket();

        for(ActionPlus action : runningActions){
            if(action.run(packet)){
                newActions.add(action);
            }else{
                action.isFirst = true;
            }
        }
        runningActions = newActions;
    }
}
