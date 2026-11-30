package org.firstinspires.ftc.teamcode.Utils.ActionUtil;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.util.ElapsedTime;

public class ActionPlus implements Action {

    protected ElapsedTime timer = new ElapsedTime();

    public boolean isFirst = true;

    @Override
    public boolean run(@NonNull TelemetryPacket telemetryPacket) {
        if(isFirst){
            timer.reset();
            isFirst = false;
        }
        return actionRun();
    }
    public boolean actionRun(){
        return false;
    }

}
