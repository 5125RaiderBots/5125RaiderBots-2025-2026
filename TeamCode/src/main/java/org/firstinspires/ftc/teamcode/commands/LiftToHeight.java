package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.hardware.motors.Motor;

import org.firstinspires.ftc.teamcode.subsystems.Lift;

public class LiftToHeight extends CommandBase {
    Lift s_lift;
    double height;


    public LiftToHeight(Lift s_lift , double height){
        this.s_lift = s_lift;
        this.height = height;

    }

    @Override
    public void initialize() {
        s_lift.setTolerance(25);
        s_lift.setRunMode(Motor.RunMode.PositionControl);


       s_lift.setTarget(height);


    }

    @Override
    public void execute() {
        s_lift.run(1);
    }

    @Override
    public void end(boolean interrupted) {
        s_lift.stop();
        s_lift.setRunMode(Motor.RunMode.RawPower);

    }

    @Override
    public boolean isFinished() {
        return s_lift.atTarget();
    }
}

