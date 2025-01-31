package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Intake extends SubsystemBase {
    Motor intake;
    Telemetry telemetry;

    public Intake(HardwareMap hwMap, Telemetry telemetry){
        intake = new Motor(hwMap, "intake");
        intake.setInverted(true);
        intake.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        this.telemetry = telemetry;
    }


    public void spit(){
        intake.set(.7);

    }

    public void release(){
        intake.set(.1);
    }

    public void hold(){intake.set(-1);}

    public void suck(){
       intake.set(-.75) ;
       //-.65 1/25/2025 12:53PM

    }

    public void stop(){
        intake.set(-.1);
    }



}
