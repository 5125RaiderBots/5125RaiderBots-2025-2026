package org.firstinspires.ftc.teamcode.Auto;

import android.app.Notification;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.onbotjava.handlers.file.NewFile;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.commands.ActionCommand;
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
    ActionCommand p1,p2,p3,p4,p5,p6;



    @Override
    public void initialize() {

        Pose2d initialPose = new Pose2d(37.7, 64, Math.toRadians(0));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        s_drive = new Drive(hardwareMap, telemetry);
        s_drive = new Drive(hardwareMap,telemetry);
        s_intake = new Intake(hardwareMap,telemetry);
        s_lift = new Lift(hardwareMap,telemetry);
        s_elbow = new Elbow(hardwareMap,telemetry);

        TrajectoryActionBuilder path1 = drive.actionBuilder(initialPose).strafeTo(new Vector2d(34,24));
        TrajectoryActionBuilder path2 = path1.endTrajectory().fresh().splineTo(new Vector2d(48,48),Math.toRadians(-45));
        TrajectoryActionBuilder path3 = path2.endTrajectory().fresh().splineTo(new Vector2d(45,24),Math.toRadians(0));
        TrajectoryActionBuilder path4 = path3.endTrajectory().fresh().splineTo(new Vector2d(48,48),Math.toRadians(-45));
        TrajectoryActionBuilder path5 = path4.endTrajectory().fresh().splineTo(new Vector2d(56,24),Math.toRadians(0));
        TrajectoryActionBuilder path6 = path5.endTrajectory().fresh().splineTo(new Vector2d(48,48),Math.toRadians(-45));


        p1 = new ActionCommand(path1.build());
        p2 = new ActionCommand(path2.build());
        p3 = new ActionCommand(path3.build());
        p4 = new ActionCommand(path4.build());
        p5 = new ActionCommand(path5.build());
        p6 = new ActionCommand(path6.build());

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



        schedule(new SequentialCommandGroup(elbw0,new ParallelCommandGroup(lift1,elbw1), intk1, new WaitCommand(500), new ParallelCommandGroup(intk2,lift2,elbw2),p1,new ParallelCommandGroup(elbw3,intk3), new WaitCommand(2050),new ParallelCommandGroup(elbw4,intk4),p2,new ParallelCommandGroup(lift3,elbw5), intk5, new WaitCommand(500), new ParallelCommandGroup(intk6,lift4,elbw6), new TurnToAngle(s_drive,90),new DriveDistanceY(s_drive,-15), new TurnToAngle(s_drive, 180),new DriveDistanceY(s_drive,5), new InstantCommand(s_elbow::touch), p3, new ParallelCommandGroup(elbw7,intk7), new WaitCommand(2050),new ParallelCommandGroup(elbw8,intk8),p4,new ParallelCommandGroup(lift5,elbw9), intk9, new WaitCommand(500), new ParallelCommandGroup(intk10,lift6,elbw10),p5,new ParallelCommandGroup(elbw11,intk11), new WaitCommand(2050),new ParallelCommandGroup(elbw12,intk12),p6,new ParallelCommandGroup(lift7,elbw13), intk13, new WaitCommand(500), new ParallelCommandGroup(intk14,lift8,elbw14)));
    }
}
