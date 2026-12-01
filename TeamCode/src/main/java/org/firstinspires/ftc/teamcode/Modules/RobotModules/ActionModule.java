package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.ActionUtil.ActionPlus;

import java.util.ArrayList;
import java.util.List;

public class ActionModule implements Module {



    @Override
    public void update() {
        List<ActionPlus> actions = RobotInfo.getInstance().runningActions;
        TelemetryPacket packet = new TelemetryPacket();

        for (ActionPlus action : new ArrayList<>(actions)) {
            if (!action.run(packet)) {
                actions.remove(action);
                action.isFirst = true;
            }
        }
    }
}
