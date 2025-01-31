package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.Subsystem;
import com.qualcomm.robotcore.robocol.Command;

import java.util.Set;

public class ActionCommand extends CommandBase {

    private final Action action;
    //private final Set<Subsystem> requirements;
    private boolean finished = false;

    public ActionCommand(Action action) {

        this.action = action;

    }

    /*@Override
    public Set<Subsystem> getRequirements() {
        return requirements;
    }*/

    @Override
    public void execute() {
        TelemetryPacket packet = new TelemetryPacket();
        action.preview(packet.fieldOverlay());
        finished = !action.run(packet);
        FtcDashboard.getInstance().sendTelemetryPacket(packet);
    }

    @Override
    public boolean isFinished() {
        return finished;
    }

}
