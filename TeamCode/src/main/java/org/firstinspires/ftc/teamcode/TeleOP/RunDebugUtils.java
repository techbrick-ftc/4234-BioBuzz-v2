package org.firstinspires.ftc.teamcode.TeleOP;

import org.firstinspires.ftc.teamcode.Systems.SubTools;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Utils and Testing")
public class RunDebugUtils extends LinearOpMode {

    private int optionIndex;
    private boolean runSelected = false;

    // Utils are accessed from this array with each tool assigned a value starting at 0, see SubTools.java
    final private String[] options = {
        "Turret Position Testing",
        "Auto Data Persistence Test"
    };

    private final int optionsCount = options.length;

    @Override
    public void runOpMode() throws InterruptedException {

        while (!isStopRequested() && !runSelected) {
            if (gamepad1.dpadLeftWasPressed()) {
                optionIndex = Math.floorMod((optionIndex - 1), optionsCount);
            } else if (gamepad1.dpadRightWasPressed()) {
                optionIndex = Math.floorMod((optionIndex + 1), optionsCount);
            }

            if (gamepad1.xWasReleased()) {
                runSelected = true;
            }

            telemetry.addLine("This OPMode contains debug tools and testing sub-programs.");
            telemetry.addLine("Use the DPad to select a program, press X to confirm selection, then press ▶ to run.");
            telemetry.addLine();
            telemetry.addData("Currently selected:", options[optionIndex]);

            telemetry.update();

        }

        telemetry.addLine(String.join("", "Press ▶ to run ", options[optionIndex], ". Press ⏹ to cancel."));
        telemetry.update();

        waitForStart();

        switch (optionIndex) {
        case 0:
            while (opModeIsActive()) {
                SubTools.T1TurretTest(hardwareMap, telemetry);
            }
            break;
        case 1:
            while (opModeIsActive()) {
                SubTools.T2PersistenceTest(hardwareMap, telemetry);
            }
            break;
        case 2:
            while (opModeIsActive()) {

            }
            break;
        default:
            while (opModeIsActive()) {

            }
            break;
        }



    }
}
