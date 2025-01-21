package org.firstinspires.ftc.teamcode.Auto;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.onbotjava.handlers.file.NewFile;
import org.firstinspires.ftc.teamcode.commands.DriveDistanceX;
import org.firstinspires.ftc.teamcode.commands.DriveDistanceY;
import org.firstinspires.ftc.teamcode.commands.LiftDistance;
import org.firstinspires.ftc.teamcode.commands.LiftToHeight;
import org.firstinspires.ftc.teamcode.commands.TurnToAngle;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.Elbow;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Lift;

@Autonomous (name = "BlueLeft")
public class BlueLeft extends CommandOpMode {

    Drive s_drive;
    Intake s_intake;
    Lift s_lift;
    Elbow s_elbow;
    Command y1,y2,y3,y4,y5,y6, y7, y8;
    Command x1;
    Command rx1,rx2,rx3,rx4,rx5;
    Command intk1, intk2, intk3,intk4,intk5,intk6, intk7,intk8, intk9,intk10, intk11, intk12,intk13,intk14;
    Command lift1, lift2,lift3,lift4, lift5,lift6,lift7,lift8;
    Command elbw0,elbw1, elbw2,elbw3,elbw4,elbw5,elbw6,elbw7,elbw8, elbw9,elbw10, elbw11, elbw12,elbw13,elbw14;



    @Override
    public void initialize() {
        s_drive = new Drive(hardwareMap, telemetry);
        s_drive = new Drive(hardwareMap,telemetry);
        s_intake = new Intake(hardwareMap,telemetry);
        s_lift = new Lift(hardwareMap,telemetry);
        s_elbow = new Elbow(hardwareMap,telemetry);


        elbw0 = new InstantCommand(s_elbow::reset);
        lift1 = new LiftToHeight(s_lift,40);
        elbw1 = new InstantCommand(s_elbow::score);
        intk1 = new InstantCommand(s_intake::spit);
        intk2 = new InstantCommand(s_intake::stop);
        lift2 = new LiftToHeight(s_lift,0);
        elbw2 = new InstantCommand(s_elbow::reset);
        y1= new DriveDistanceY(s_drive,-2.5);
        x1 = new DriveDistanceX(s_drive,33);
        elbw3 = new InstantCommand(s_elbow::intake);
        intk3 = new InstantCommand(s_intake::suck);
        elbw4 = new InstantCommand(s_elbow::reset);
        intk4 = new InstantCommand(s_intake::stop);
        rx1 = new TurnToAngle(s_drive,45);
        y2 = new DriveDistanceY(s_drive,16);
        lift3 = new LiftToHeight(s_lift,40);
        elbw5 = new InstantCommand(s_elbow::score);
        intk5 = new InstantCommand(s_intake::spit);
        intk6 = new InstantCommand(s_intake::stop);
        lift4 = new LiftToHeight(s_lift,0);
        elbw6 = new InstantCommand(s_elbow::reset);
        y3 = new DriveDistanceY(s_drive,-11.75);
        rx2 = new TurnToAngle(s_drive,0);
        y4 = new DriveDistanceY(s_drive,7);
        elbw7 = new InstantCommand(s_elbow::intake);
        intk7 = new InstantCommand(s_intake::suck);
        elbw8 = new InstantCommand(s_elbow::reset);
        intk8 = new InstantCommand(s_intake::stop);
        rx3 = new TurnToAngle(s_drive,50);
        y5 = new DriveDistanceY(s_drive,11.5);
        lift5 = new LiftToHeight(s_lift,40);
        elbw9 = new InstantCommand(s_elbow::score);
        intk9 = new InstantCommand(s_intake::spit);
        intk10 = new InstantCommand(s_intake::stop);
        lift6 = new LiftToHeight(s_lift,0);
        elbw10 = new InstantCommand(s_elbow::reset);
        y6 = new DriveDistanceY(s_drive,-9.5);
        rx4 = new TurnToAngle(s_drive,0);
        y7 = new DriveDistanceY(s_drive,4.45);
        elbw11 = new InstantCommand(s_elbow::intake);
        intk11 = new InstantCommand(s_intake::suck);
        elbw12 = new InstantCommand(s_elbow::reset);
        intk12 = new InstantCommand(s_intake::stop);
        rx5 = new TurnToAngle(s_drive,66);
        y8 = new DriveDistanceY(s_drive,11);
        lift7 = new LiftToHeight(s_lift,40);
        elbw13 = new InstantCommand(s_elbow::score);
        intk13 = new InstantCommand(s_intake::spit);
        intk14 = new InstantCommand(s_intake::stop);
        lift8 = new LiftToHeight(s_lift,0);
        elbw14 = new InstantCommand(s_elbow::reset);



    schedule(new SequentialCommandGroup(elbw0,new ParallelCommandGroup(lift1,elbw1), intk1, new WaitCommand(500), new ParallelCommandGroup(intk2,lift2,elbw2),y1,new WaitCommand(200),x1,new WaitCommand(100),new ParallelCommandGroup(elbw3,intk3), new WaitCommand(2050),new ParallelCommandGroup(elbw4,intk4),rx1,y2,new ParallelCommandGroup(lift3,elbw5), intk5, new WaitCommand(500), new ParallelCommandGroup(intk6,lift4,elbw6)/*, new TurnToAngle(s_drive,90),new DriveDistanceY(s_drive,-15), new TurnToAngle(s_drive, 180),new DriveDistanceY(s_drive,5), new InstantCommand(s_elbow::touch), y3,rx2,y4, new ParallelCommandGroup(elbw7,intk7), new WaitCommand(2050),new ParallelCommandGroup(elbw8,intk8),rx3,y5,new ParallelCommandGroup(lift5,elbw9), intk9, new WaitCommand(500), new ParallelCommandGroup(intk10,lift6,elbw10),y6,rx4,y7,new ParallelCommandGroup(elbw11,intk11), new WaitCommand(2050),new ParallelCommandGroup(elbw12,intk12),rx5,y8,new ParallelCommandGroup(lift7,elbw13), intk13, new WaitCommand(500), new ParallelCommandGroup(intk14,lift8,elbw14)*/));
    }
}
