package org.firstinspires.ftc.teamcode.Modules;

import org.firstinspires.ftc.teamcode.Modules.RobotModules.ActionModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.DriveTrainModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.GunModule;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.Localizer;
import org.firstinspires.ftc.teamcode.Modules.RobotModules.TransferModule;

import java.util.ArrayList;
import java.util.Arrays;

public class ModulesFactory {
    private final ArrayList<Module> modules = new ArrayList<>();
    public ArrayList<Module> getModules() {
        return modules;
    }

    public void init(){
        modules.addAll(Arrays.asList(create()));
    }

    public Module[] create(){
        return new Module[]{
                   new Localizer(),new GunModule(),new DriveTrainModule(),new TransferModule(),new ActionModule()
        };
    }
}//new Localizer(),new GunModule(),new DriveTrainModule(),new TransferModule(),new ActionModule()
