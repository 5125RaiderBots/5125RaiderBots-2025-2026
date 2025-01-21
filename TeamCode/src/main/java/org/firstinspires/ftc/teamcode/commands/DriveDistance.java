package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Drive;

public class DriveDistance extends CommandBase {
    private final double x,y,rx,k;
    private final Drive s_drive;

    public DriveDistance(Drive s_drive, double x, double y, double rx,double k){
        this.x=x;
        this.y=y;
        this.rx=rx;
        this.s_drive=s_drive;
        this.k=k;
    }

    @Override
    public void initialize() {
        s_drive.resetEncoders();
        s_drive.resetGyro();
    }

    @Override
    public void execute() {
        s_drive.robotCentricDrive((x-s_drive.getCEnc().getAsDouble())*k, (y-s_drive.getLEnc().getAsDouble())*k, rx-s_drive.getFieldYaw());
    }

    @Override
    public void end(boolean interrupted) {
        s_drive.stop();
    }

    @Override
    public boolean isFinished() {
        return Math.abs(Math.abs((s_drive.getCEnc().getAsDouble()))-Math.abs(x)) < 1 &&
                Math.abs(Math.abs((s_drive.getLEnc().getAsDouble()))-Math.abs(y)) < 1 &&
                Math.abs(s_drive.getFieldYaw()- rx) < 3;
    }
}
