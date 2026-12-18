package org.firstinspires.ftc.teamcode.Systems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Systems.SubTurret;
public class SubTools {

    public SubTools() {

    }

    public static void T1TurretTest(HardwareMap hardwareMap, Telemetry telemetry) {
        SubTurret.turretTo(gamepad1.left_stick_x * 90.0, hardwareMap);
    }

    public static void T2PersistenceTest(HardwareMap hardwareMap, Telemetry telemetry) {

        telemetry.addLine("Data persistence test");
        telemetry.addLine();


        if(SubData.getTeam() == SubData.Team.BLUE) {
            telemetry.addLine("Blue Team");
        } else if (SubData.getTeam() == SubData.Team.RED) {
            telemetry.addLine("Red Team");
        } else if (SubData.getTeam() == SubData.Team.UNDEFINED) {
            telemetry.addLine("Team is Undefined");
        } else if (SubData.getTeam() == SubData.Team.NONE) {
            telemetry.addLine("No team set");
        } else {
            telemetry.addLine("Stored team is not recognised or was not added to test. This is likely an error");
        }

        if(SubData.getTeamBlame() == SubData.Blame.AUTO) {
            telemetry.addLine("Team was set in auto");
        } else if (SubData.getTeamBlame() == SubData.Blame.TELEOP) {
            telemetry.addLine("Team was set in Auto");
        } else if (SubData.getTeamBlame() == SubData.Blame.UNDEFINED) {
            telemetry.addLine("No Blame set for team color, team color likely not set or set incorrectly");
        } else if (SubData.getTeamBlame() == SubData.Blame.MISC) {
            telemetry.addLine("Blame marked as misc");
        } else {
            telemetry.addLine("Blame is set to an option that is not recognised by this test. This is likely an error");
        }

        if(SubData.getSaw() == SubData.Seesaw.GARDEN_SIDE_UP) {
            telemetry.addLine("Saw marked as garden side up");
        } else if (SubData.getSaw() == SubData.Seesaw.LOADING_ZONE_SIDE_UP) {
            telemetry.addLine("Saw as loading zone side up");
        } else if (SubData.getSaw() == SubData.Seesaw.UNDEFINED) {
            telemetry.addLine("Saw position not set");
        } else {
            telemetry.addLine("Saw is perfectly balanced or something idk");
        }

        telemetry.update();

    }

    public static void T3IDKTest(HardwareMap hardwareMap, Telemetry telemetry) {

    }



}
