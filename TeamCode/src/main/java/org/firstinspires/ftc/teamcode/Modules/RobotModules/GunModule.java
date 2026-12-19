package org.firstinspires.ftc.teamcode.Modules.RobotModules;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.gunConfig;
import static org.firstinspires.ftc.teamcode.Utils.Utils.samePos;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Hardware.DevicePool;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Hardware.Devices.ServoMotor;
import org.firstinspires.ftc.teamcode.Modules.Module;
import org.firstinspires.ftc.teamcode.Service.RobotInfo;
import org.firstinspires.ftc.teamcode.Utils.PID.Pid;
import org.firstinspires.ftc.teamcode.Utils.Utils;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Pose;
import org.firstinspires.ftc.teamcode.Utils.Vectors.Vector2d;
import org.opencv.core.Mat;

import java.util.Vector;

public class GunModule implements Module {

    ServoMotor servoMotor;

    Servo gunServo;

    DcMototPlus gunMotor;

    DcMototPlus gunMotor2;

    Pid pid;


    private Vector2d lastPos;
    private Pose curPos;
    private Vector2d goalPos;

    private final double con = Math.sqrt(9.8/(2*gunConfig.zDist));
    private final double h = 4*gunConfig.zDist*gunConfig.zDist;

    private Double turn;
    private double gunTurn;

    private boolean gunEnabled = false;

    private double v1;
    private double v2;

    public  double pow = 0;

    public double vels;

    public double angle;
    public double servoAngle = 0;

    public double serv;

    public   double power = 0;
    double tick = 28;

    private static final double VEL_WINDOW_S = 0.04;
    private static final double EMA_ALPHA = 0.8;
    private static final double MAX_POW_DELTA = 0.2;
    private static final double TARGET_RPM = 3500;

    private double lastPosVel;
    private long lastTimeVel;
    private double velRaw = 0;

    @Override
    public void init() {
        RobotInfo.getInstance().gunModule = this;
        curPos = RobotInfo.getInstance().robotPos;
        goalPos = RobotInfo.getInstance().goalPose;
        turn = RobotInfo.getInstance().gunAngle;

        lastPos = new Vector2d(curPos.vector);

        servoMotor =  DevicePool.getInstance().servoMotor;
        gunServo = DevicePool.getInstance().gunServo;
        gunMotor = DevicePool.getInstance().gunMotorP;
        gunMotor2 = DevicePool.getInstance().gunGunMotorP2;



        pid = new Pid(gunConfig.gunPid);

        pid.isDAccessible = true;
        pid.setTargetD(0);
        lastPosVel = gunMotor.getPosition();
        lastTimeVel = System.nanoTime();
    }

    @Override
    public void update() {
        RobotInfo info = RobotInfo.getInstance();
        curPos = info.robotPos;
        goalPos = info.goalPose;

            lastPos = new Vector2d(curPos.vector);

            turn = Math.atan2(goalPos.y-curPos.vector.y,goalPos.x-curPos.vector.x);

            if(turn<0){
                turn += 2*Math.PI;
            }



            Vector2d lV = new Vector2d(curPos.vector);
            lV.minus(goalPos);
            double l2 = lV.x* lV.x+lV.y*lV.y;
            double hyp = Math.sqrt(l2+h);

            v1 = hyp * con;

            angle = 0.5 * Math.acos((l2 - h)/(l2 + h));


    }
    @Override
    public void lateUpdate() {
        v2 = v1 / (2 * Math.PI * gunConfig.radFlyWheal);

        double a = Utils.cut(gunConfig.angelMin, gunConfig.angelMax, angle);
        servoAngle = (a - gunConfig.angelMin) / (gunConfig.angelMax - gunConfig.angelMin);

        double error = turn - curPos.h;
        gunTurn = Math.atan2(Math.sin(error), Math.cos(error));
        servoMotor.setPos(-gunTurn);
        serv = servoMotor.getPos();

        long now = System.nanoTime();
        double pos = gunMotor.getPosition();
        double dtWin = (now - lastTimeVel) / 1_000_000_000.0;
        if (dtWin >= VEL_WINDOW_S) {
            double raw = ((pos - lastPosVel) / tick) / dtWin * 60.0;
            velRaw = EMA_ALPHA * velRaw + (1.0 - EMA_ALPHA) * raw;
            lastPosVel = pos;
            lastTimeVel = now;
        }
        vels = velRaw;

        pid.setTarget(TARGET_RPM);
        pid.setPos(vels);
        pid.setPosD(vels);
        pid.update();

        power = -pid.getU();

        if (gunEnabled) {
            double delta = clamp(power - pow, -MAX_POW_DELTA, MAX_POW_DELTA);
            pow = clamp(pow + delta, -1.0, 1.0);
        } else {

            double delta = clamp(0.0 - pow, -MAX_POW_DELTA, MAX_POW_DELTA);
            pow = clamp(pow + delta, -1.0, 1.0);
        }
    }

    private static double clamp(double v, double lo, double hi) {
        return v < lo ? lo : (v > hi ? hi : v);
    }
    @Override
    public void deviceSetUpdate(){
        servoMotor.update();
        gunServo.setPosition(servoAngle);
        gunMotor.setPower(pow);
        gunMotor2.setPower(pow);
    }
    public void gunOn()  { gunEnabled = true; }
    public void gunOff() { gunEnabled = false; pow = 0; }
}

/*
ок, мне че надо?

нужно чтобы по изменению состояния или по вызову метода у меня
1) включался маховик
2)когда маховик на нужных оборотах открывалась заслонка в трансфере
3)кд пару сек
4)трансфер подает шарики
5)считывается сколько шариков выстрелило и заканчивает стрелять

при этом пушка постоянно настраивается на ворота

как?

ну логично сделать это одной последовательностью действий, но трансфер и пушка это 2 модуля, как их связать?
через машину состояний калл какой то, ибо много состояний на все эти операции, как бы на каждый пункт по
состоянию еще и обратную связь постоянно давать, надо как то нормальные запросы между классами сделать
ну можно кнч через ивенты но я не хочу

пу пу пу

по сути я могу сделать статичную ссылку на все модули и закидывать ее в роботИнфо на инициализации,
а все подобные последовательности действий вынести в отдельное место и вызывать их и в автономе и в телеопе

по идее кайф, но можно и без статика, а то это колхоз какой то, наверное можно просто при создании все модули
передавать куда нибудь

по идее тогда эти последовательности действий будет удобно обернуть в родранеровские экшены

кайф)

подумал. Думаю немного колхоз, но хотя бы как то
 */