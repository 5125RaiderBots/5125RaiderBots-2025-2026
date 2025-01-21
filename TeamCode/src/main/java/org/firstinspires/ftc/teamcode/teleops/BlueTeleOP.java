package org.firstinspires.ftc.teamcode.teleops;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.DriveToPoint;
import org.firstinspires.ftc.teamcode.commands.FieldCentric;
import org.firstinspires.ftc.teamcode.commands.LiftDistance;
import org.firstinspires.ftc.teamcode.commands.LiftManual;
import org.firstinspires.ftc.teamcode.commands.LiftToHeight;
import org.firstinspires.ftc.teamcode.commands.RobotCentric;
import org.firstinspires.ftc.teamcode.commands.TurnToAngle;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.Elbow;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Lift;


@TeleOp(name = "BlueTeleOP")
public class BlueTeleOP extends CommandOpMode {
    Drive s_drive;
    Lift s_lift;
    Intake s_intake;
    Elbow s_elbow;


    FieldCentric f_drive;
    RobotCentric r_drive;
    LiftManual m_lift;
    Command slow, fast, open, close, autoOpen, autoClose, reverse, standard;
    Command lifterUP,lifterDOWN, liftZoneUp, liftZoneDown, liftMax, liftMin, liftSpec;
    Command elbowIntake, elbowReset, elbowScore, elbowHold, elbowBar, elbowSpecimen;
    RunCommand hang;
    InstantCommand intake, outtake, intakeReset;
    InstantCommand stop;
    ParallelCommandGroup score, revert;
    SequentialCommandGroup reset,goBack;
    GamepadEx gp1 ,gp2;
    InstantCommand scoreTest, resetTest;
    Command autoIntake;
    SequentialCommandGroup autoLineup;



    @Override
    public void initialize(){

        gp1 = new GamepadEx(gamepad1);
        gp2 = new GamepadEx(gamepad2);

        s_drive = new Drive(hardwareMap, telemetry);
        s_intake = new Intake(hardwareMap, telemetry);
        s_lift = new Lift(hardwareMap, telemetry);
        s_elbow = new Elbow(hardwareMap, telemetry);


        m_lift = new LiftManual(s_lift,gp2::getLeftY);


        liftZoneUp = new InstantCommand(()-> s_lift.changeArea(1));
        liftZoneDown = new InstantCommand(()-> s_lift.changeArea(-1));
        liftMax = new InstantCommand(()-> s_lift.changeArea(3));
        liftMin = new InstantCommand(()-> s_lift.changeArea(-3));

        liftSpec = new LiftToHeight(s_lift, 16);
        lifterUP = new LiftDistance(s_lift, false);
        lifterDOWN = new LiftDistance(s_lift, false);

        intake = new InstantCommand(s_intake::suck);
        outtake = new InstantCommand(s_intake::spit);
        stop = new InstantCommand(s_intake::stop);


        elbowReset = new InstantCommand(s_elbow::reset);
        elbowIntake = new InstantCommand(s_elbow::intake);
        elbowScore = new InstantCommand(s_elbow::score);
        elbowHold = new InstantCommand(s_elbow::reset);
        elbowBar = new InstantCommand(s_elbow::intake);
        elbowSpecimen = new InstantCommand(s_elbow::specimen);




        f_drive = new FieldCentric(s_drive, gp1::getLeftX, gp1::getLeftY, gp1::getRightX);
        r_drive = new RobotCentric(s_drive, gp1::getLeftX, gp1::getLeftY, gp1::getRightX);


        slow = new InstantCommand(()->s_drive.setMult(.4));
        fast = new InstantCommand(()->s_drive.setMult(1));

        reverse = new ParallelCommandGroup( new InstantCommand(()->s_drive.setDirection(-1)), new InstantCommand(()->s_drive.setTurn(180)));
        standard = new ParallelCommandGroup( new InstantCommand(()->s_drive.setDirection(1)), new InstantCommand(()->s_drive.setTurn(0)));

        autoLineup = new SequentialCommandGroup(new DriveToPoint(s_drive,48,48));

        /*open = new InstantCommand(s_intake::open);
        autoOpen = new InstantCommand(s_intake::open);
        close = new InstantCommand(s_intake::close);
        autoClose = new InstantCommand(s_intake::close);*/

        //score = new ParallelCommandGroup(lifterUP, elbowScore);
        reset = new SequentialCommandGroup(

                new InstantCommand(s_intake::spit),
                new WaitCommand(1000),
                liftMin,
                new ParallelCommandGroup(
                        new InstantCommand(s_intake::stop),
                        elbowReset, lifterDOWN)
        );



        //TODO: Scoring Command Groups


        //gp1.getGamepadButton(GamepadKeys.Button.Y).toggleWhenPressed(r_drive, f_drive);
        gp1.getGamepadButton(GamepadKeys.Button.A).whenHeld(slow).whenReleased(fast);
        //gp1.getGamepadButton(GamepadKeys.Button.B).toggleWhenPressed(reverse, standard);
        gp1.getGamepadButton(GamepadKeys.Button.X).whenHeld(new SequentialCommandGroup(autoLineup, new TurnToAngle(s_drive,135)));

        gp2.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(liftZoneUp);
        gp2.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(liftZoneDown);
        //gp2.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(new InstantCommand(s_elbow::score));
        //gp2.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new SequentialCommandGroup(new InstantCommand(s_intake::suck), elbowSpecimen));
        //gp2.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(new InstantCommand(s_intake::release));

        gp2.getGamepadButton(GamepadKeys.Button.A).whileHeld(new ParallelCommandGroup(elbowIntake,intake)).whenReleased(new ParallelCommandGroup(stop,elbowHold));
        gp2.getGamepadButton(GamepadKeys.Button.B).whileHeld(new ParallelCommandGroup(elbowScore,lifterUP)).whenReleased(reset);
        gp2.getGamepadButton(GamepadKeys.Button.X).whileHeld(new ParallelCommandGroup(elbowSpecimen, liftSpec, new InstantCommand(s_intake::hold)))/*.whenReleased(new ParallelCommandGroup(new InstantCommand(s_intake::stop), new InstantCommand(s_elbow::reset), new LiftToHeight(s_lift,0)))*/;
        gp2.getGamepadButton(GamepadKeys.Button.Y).whileHeld(new ParallelCommandGroup( new InstantCommand( s_elbow::specimen), new InstantCommand(s_intake::suck))).whenReleased(new ParallelCommandGroup( new InstantCommand(s_elbow::reset), new InstantCommand(s_intake::stop)));
        //gp2.getGamepadButton(GamepadKeys.Button.B).whenPressed(new InstantCommand(s_elbow::score)).whenReleased(new SequentialCommandGroup(new InstantCommand(s_intake::spit), new WaitCommand(1000), new InstantCommand(s_intake::stop), new InstantCommand(s_elbow::reset) ));
        gp2.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(new SequentialCommandGroup(new InstantCommand( ()->s_elbow.setMode(false)), new InstantCommand(s_elbow::reset)));
        gp2.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(new SequentialCommandGroup(new InstantCommand( ()->s_elbow.setMode(true)), new InstantCommand(s_elbow::reset)));
        gp2.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new RunCommand(()->s_lift.run(-1)));
        gp2.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(new RunCommand(()->s_lift.run(0)));

        //gp2.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(scoreTest);
        //gp2.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(elbowTest);


        register(s_drive, s_lift/*,s_hang*/);
        s_drive.setDefaultCommand(r_drive);
        s_lift.setDefaultCommand(m_lift);
//        s_hang.setDefaultCommand(hang);

    }

}

