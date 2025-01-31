package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.hardware.SimpleServo;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Elbow extends SubsystemBase {
    SimpleServo elbow1, elbow2;
    //Motor elbow;
    Telemetry telemetry;
    boolean mode=true;

    public Elbow(HardwareMap hwMap, Telemetry telemetry){
        /*elbow = new Motor(hwMap,"elbow");
        elbow.setInverted(false);
        elbow.setRunMode(Motor.RunMode.PositionControl);
        elbow.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        elbow.setPositionTolerance(5);
        elbow.setTargetPosition(0);*/
        //elbow.setPositionCoefficient(1);

        elbow1 = new SimpleServo(hwMap, "elbow1",-0,360, AngleUnit.DEGREES);
        elbow1.setInverted(true);
        elbow2 = new SimpleServo(hwMap, "elbow2",-0,360, AngleUnit.DEGREES);


        elbow2.setInverted(false);
        elbow1.turnToAngle(0);
        elbow2.turnToAngle(0);
        this.telemetry=telemetry;
    }

    @Override
    public void periodic() {
        telemetry.addData("Elbow1:", this.elbow1.getAngle());

    }

    //TODO: Elbow angle



    public void intake(){
        if(mode){
            elbow1.turnToAngle(258);
            elbow2.turnToAngle(258);}
        else{ elbow1.turnToAngle(262);
            elbow2.turnToAngle(262);}
        //*248* 1/9/2025 2:51PM
    }
    public void score(){
        elbow1.turnToAngle(140);
        elbow2.turnToAngle(140);
    }
    public void reset(){
        if(mode){
        elbow1.turnToAngle(5);
         elbow2.turnToAngle(5);}
        else{ elbow1.turnToAngle(180);
            elbow2.turnToAngle(180);}
    }

    public void specimen(){
        elbow1.turnToAngle(235);
        elbow2.turnToAngle(235);
    }

    public void touch(){
        elbow1.turnToAngle(120);
        elbow2.turnToAngle(120);
    }

    public void setMode(boolean b){
        mode =b;
    }
    /* public void intake(){
        elbow.setTargetPosition(135);

    }

    public void score(){
        elbow.setTargetPosition(90);
    }

    public void reset(){
        elbow.setTargetPosition(20);
    }

    public void specimen(){
        elbow.setTargetPosition(10);
    }

    public boolean atTarget(){
        return elbow.atTargetPosition();
    }*/
}
