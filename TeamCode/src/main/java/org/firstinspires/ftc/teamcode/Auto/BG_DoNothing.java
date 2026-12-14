package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Systems.SubData;

@Autonomous(name = "[BluGdn] DoNothing")
public class BG_DoNothing extends OpMode {

    @Override
    public void init() {
        SubData.setTeam(SubData.Team.BLUE, SubData.Blame.AUTO);
        telemetry.addLine("On BLUE Team. Waiting for TeleOP.");
        telemetry.update();
    }

    @Override
    public void loop() {
        // Do nothing
    }
}