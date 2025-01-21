package org.firstinspires.ftc.teamcode.Auto;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.commands.DriveDistance;
import org.firstinspires.ftc.teamcode.commands.DriveDistanceX;
import org.firstinspires.ftc.teamcode.commands.DriveDistanceY;
import org.firstinspires.ftc.teamcode.commands.LiftDistance;
import org.firstinspires.ftc.teamcode.commands.LiftToHeight;
import org.firstinspires.ftc.teamcode.commands.TurnToAngle;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.Elbow;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Lift;

@Autonomous (name = "RedLeft")
public class RedLeft extends CommandOpMode {

    Drive s_drive;
    Intake s_intake;
    Lift s_lift;
    Elbow s_elbow;
    Command y1,y2,y3;
    Command hold;
    Command liftAbove, liftSpec;
    Command elbowSpec;


    @Override
    public void initialize() {
        s_drive = new Drive(hardwareMap,telemetry);
        /*s_intake = new Intake(hardwareMap,telemetry);
        s_lift = new Lift(hardwareMap,telemetry);
        s_elbow = new Elbow(hardwareMap,telemetry);

        hold = new InstantCommand(s_intake::suck);

        liftAbove = new LiftToHeight(s_lift,28);
        elbowSpec = new InstantCommand(s_elbow::specimen);
        y2 = new DriveDistanceY(s_drive,6);
        liftSpec = new LiftToHeight(s_lift,26);
        y3 = new DriveDistanceY(s_drive,-8);*/

        y1 = new DriveDistanceY(s_drive, 24);


        schedule(new SequentialCommandGroup( y1));

    }
}
