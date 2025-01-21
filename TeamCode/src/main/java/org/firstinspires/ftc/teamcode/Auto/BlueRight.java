package org.firstinspires.ftc.teamcode.Auto;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.commands.DriveDistanceX;
import org.firstinspires.ftc.teamcode.commands.DriveDistanceY;
import org.firstinspires.ftc.teamcode.commands.LiftDistance;
import org.firstinspires.ftc.teamcode.commands.TurnToAngle;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.Elbow;
import org.firstinspires.ftc.teamcode.subsystems.Lift;

@Autonomous (name = "BlueRight")
public class BlueRight extends CommandOpMode {

    Drive s_drive;
    Command y1;
    Command x1;


    @Override
    public void initialize() {
        s_drive = new Drive(hardwareMap,telemetry);
        y1 = new DriveDistanceY(s_drive, 24);
        x1 = new DriveDistanceX(s_drive,-40);


        schedule(new SequentialCommandGroup( x1));
    }
}
