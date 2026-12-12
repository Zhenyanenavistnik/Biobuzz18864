package org.firstinspires.ftc.teamcode.Service;

import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Modules.ModulesFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Service {
    private ModulesFactory factory;

    public void factoryInit(){
        factory = new ModulesFactory();
        factory.init();
        RobotInfo.resetRobotInfo();
    }

    public void modulesInit(){
        for (Module module : factory.getModules()) {
            module.init();
        }
    }

    public void update(){
        for (Module module : factory.getModules()) {
            module.deviceReadUpdate();
        }

        for (Module module : factory.getModules()) {
            module.update();
        }

        for (Module module : factory.getModules()) {
            module.lateUpdate();
        }

        for (Module module : factory.getModules()) {
            module.deviceSetUpdate();
        }
    }


}
/*
так ту ду лист емае

1) написать пулл для потоков под экшн
2) написать экшны
3) написать телеоп
4) проверить, что у меня есть все дял телеопа
5)добавить пид на пушку

1)сделать ограничение поворота пушки при нуле
2)сделать поле ориентированное управление
3)добавить родраннер
4)настроить пинпоинт в рр
 */


