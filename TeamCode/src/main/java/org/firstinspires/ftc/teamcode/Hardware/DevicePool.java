package org.firstinspires.ftc.teamcode.Hardware;

import static org.firstinspires.ftc.teamcode.Config.StartConfig.gunConfig;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Config.StartConfig;
import org.firstinspires.ftc.teamcode.Hardware.Devices.DcMototPlus;
import org.firstinspires.ftc.teamcode.Hardware.Devices.PinPointPlus;
import org.firstinspires.ftc.teamcode.Hardware.Devices.ServoMotor;
import org.firstinspires.ftc.teamcode.Utils.PID.PidStatus;

public class DevicePool {

    private HardwareMap hardwareMap;
    private static final  DevicePool Instance = new DevicePool();
    public static DevicePool getInstance(){
        return Instance;
    }

    //       DEVICES          //

    public DcMototPlus gunMotorP;

    public DcMototPlus gunGunMotorP2;

    public DcMototPlus transferMotor;

    public DcMototPlus catcherMotor;

    public DcMototPlus RF;
    public DcMototPlus RB;
    public DcMototPlus LF;
    public DcMototPlus LB;

    public ServoMotor servoMotor;

    public Servo gunServo;
    public Servo transferServo;

    public PinPointPlus odo;

    public Servo shpatel;


    public void init(HardwareMap map){
        hardwareMap = map;

        shpatel = createServo("shpatel");

        servoMotor = createServoMotor("servoMotor","ServoEncoder", gunConfig.servoPid, gunConfig.servoCenter);

        gunMotorP = createDcMotorPlus("gunMotorP");

        gunGunMotorP2 = createDcMotorPlus("ServoEncoder");

        transferMotor = createDcMotorPlus("transferMotor");

        catcherMotor = createDcMotorPlus("catcherMotor");

        gunServo = createServo("gunServo");

        transferServo = createServo("transferServo");

        odo = createOdo("PinPoint");



        RF = createDcMotorPlus("RF");
        RB = createDcMotorPlus("RB");
        LF = createDcMotorPlus("LF");
        LB = createDcMotorPlus("LB");



        transferServo.scaleRange(0.39,0.9);

        gunServo.scaleRange(0.014,0.759);

        shpatel.scaleRange(0.1094,0.755);

        gunMotorP.setDir(1);

        gunGunMotorP2.setDir(-1);

        servoMotor.setDir(-1);

        transferMotor.setDir(-1);

        gunServo.setDirection(Servo.Direction.FORWARD);

        catcherMotor.setDir(-1);

        //gunMotorP.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        RF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        RF.setDir(-1);
        LF.setDir(-1);



        gunMotorP.reset();
        gunGunMotorP2.reset();

        servoMotor.reset();

        RB.reset();
        RF.reset();
        LB.reset();
        LF.reset();



        gunServo.setPosition(0.5);

        transferServo.setPosition(0);

        shpatel.setPosition(1);
    }

    private DcMototPlus createDcMotorPlus(String name){
        return new DcMototPlus(hardwareMap.get(DcMotorEx.class, name));
    }

    private ServoMotor createServoMotor(String ServoName, String EncoderName, PidStatus status,double center){
        return new ServoMotor(hardwareMap.get(CRServo.class,ServoName),hardwareMap.get(DcMotorEx.class,EncoderName),status,center);
    }
    private Servo createServo(String name){
        return hardwareMap.get(Servo.class, name);
    }

    private PinPointPlus createOdo(String name){
        return new PinPointPlus(hardwareMap.get(GoBildaPinpointDriver.class,name));
    }
}
