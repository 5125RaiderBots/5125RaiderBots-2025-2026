package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Drive;

public class DriveToPoint extends CommandBase {
    private final double x,y;
    private final Drive s_drive;

    public DriveToPoint(Drive s_drive, double x, double y){
        this.x =x;
        this.y =y;

        this.s_drive=s_drive;
    }

    @Override
    public void execute() {
        s_drive.fieldCentricDrive(-(x-s_drive.getOdomY())*.075,-(y-s_drive.getOdomX())*.075,0);
    }

    @Override
    public void end(boolean interrupted) {
        s_drive.stop();
    }

    @Override
    public boolean isFinished() {
        return (Math.abs(x-s_drive.getOdomX())<2)&&(Math.abs(y-s_drive.getOdomY())<2);
    }
}
