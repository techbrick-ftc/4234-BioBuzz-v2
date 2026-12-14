package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Systems.SubData;

@Autonomous(name = "[RedLod] DoNothing")
public class RL_DoNothing extends OpMode {

    @Override
    public void init() {
        SubData.setTeam(SubData.Team.RED, SubData.Blame.AUTO);
        telemetry.addLine("On RED Team. Waiting for TeleOP.");
        telemetry.update();
    }

    @Override
    public void loop() {
        // Do nothing
    }
}