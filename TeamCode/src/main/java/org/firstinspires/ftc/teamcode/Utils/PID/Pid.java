package org.firstinspires.ftc.teamcode.Utils.PID;

import static java.lang.Math.abs;
import static java.lang.Math.signum;

import com.qualcomm.robotcore.util.ElapsedTime;

public class Pid {
    private final PidStatus status;

    public Pid(PidStatus status) {
        this.status = status;
    }

    public String name;

    public boolean isAngle = false;
    public boolean isDAccessible = false;

    public void setName(String n) {
        name = n;
    }

    private double tLast = (double) System.nanoTime() / (double) ElapsedTime.SECOND_IN_NANO;
    private double errLast = 0;
    private double P = 0;
    private double I = 0;
    private double D = 0;
    private double F = 0;
    private double u = 0;
    private double target = 0;
    private double targetD = 0;
    private double pos = 0;
    private double posD = 0;

    // фильтр производной ошибки (EMA), чтобы D не усиливал шум
    private double dErrFilt = 0;
    private static final double D_FILTER_ALPHA = 0.7; // 0.7 = сильнее фильтр

    public void setPos(double pos) { this.pos = pos; }
    public void setTarget(double target) { this.target = target; }
    public void setTargetD(double targetD) { this.targetD = targetD; }
    public void setPosD(double posD) { this.posD = posD; }

    public double getU() { return u; }

    public void update() { calc(); }

    private double err = 0;

    private void calc() {
        err = target - pos;
        if (isAngle) err = normalize(err);

        double dErr = err - errLast;
        errLast = err;

        double tNow = (double) System.nanoTime() / (double) ElapsedTime.SECOND_IN_NANO;
        double dt = tNow - tLast;
        tLast = tNow;

        // защита от нулевого/отрицательного dt
        if (dt < 1e-4) dt = 1e-4;

        P = status.kp * err;

        // --- D с фильтром ---
        if (isDAccessible) {
            // демпфирование по скорости: D = kd * (targetD - posD)
            D = status.kd * (targetD - posD);
        } else {
            double dRaw = dErr / dt;
            dErrFilt = D_FILTER_ALPHA * dErrFilt + (1.0 - D_FILTER_ALPHA) * dRaw;
            D = status.kd * dErrFilt;
        }

        // --- feedforward ---
        // offset убран из signum(err) -> плавный tanh, чтобы не было ступеньки на переходе через 0
        double offsetTerm = status.offset * Math.tanh(err / 50.0);
        F = status.kf * target + offsetTerm;

        // мёртвая зона по ошибке: обнуляем P, I, D (а не только P)
        if (abs(err) < status.errorBorder) {
            P = 0;
            D = 0;
            // I не обнуляем, но и не интегрируем в зоне
        } else {
            I += status.ki * err * dt;
        }

        if (abs(I) > status.maxI) {
            I = status.maxI * signum(I);
        }

        double uUnsat = P + I + D + F;
        double uSat = clamp(uUnsat, -1.0, 1.0);

        // anti-windup: если выход в насыщении и ошибка толкает туда же — откатываем интегратор
        if (uSat != uUnsat && signum(err) == signum(uUnsat)) {
            I -= status.ki * err * dt;
            if (abs(I) > status.maxI) I = status.maxI * signum(I);
        }

        if (abs(uSat) < status.zeroBorder) uSat = 0;

        this.u = uSat;
    }

    private static double clamp(double v, double lo, double hi) {
        return v < lo ? lo : (v > hi ? hi : v);
    }

    private double normalize(double angle) {
        while (abs(angle) > Math.PI) angle -= 2 * Math.PI * signum(angle);
        return angle;
    }
}