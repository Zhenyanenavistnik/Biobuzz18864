package org.firstinspires.ftc.teamcode.OpModes.Tests;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.OpModes.BaseOpMode;

import java.util.concurrent.Future;

public class TestTeleop extends BaseOpMode {

    private Future<?> shootFuture = null;


    @Override
    protected void initRun() {

    }

    @Override
    protected void loopRun() {
        if (gamepad1.a && shootFuture == null) {
            try {
                shootFuture = sequencePool.submit(robotCommand.shot());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // Проверка: закончился ли выстрел — сбрасываем ссылку
        if (shootFuture != null && shootFuture.isDone()) {
            shootFuture = null;  // теперь можно запускать следующий
        }
    }
}
