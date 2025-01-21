/*
package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.hardware.SimpleServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Outtake extends SubsystemBase {
    SimpleServo outtake;
    Telemetry telemetry;

    public Outtake(HardwareMap hwMap, Telemetry telemetry){
        outtake = new SimpleServo(hwMap, "out", -0,360);
        this.telemetry = telemetry;
        outtake.turnToAngle(0);
    }

    public void open(){
        outtake.turnToAngle(0);
    }

    public void close(){
        outtake.turnToAngle(60);
    }

}
*/
