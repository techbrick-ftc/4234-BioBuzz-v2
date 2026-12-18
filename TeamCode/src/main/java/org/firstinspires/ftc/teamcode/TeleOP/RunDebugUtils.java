package org.firstinspires.ftc.teamcode.TeleOP;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Utils and Testing")
public class RunDebugUtils extends LinearOpMode {

    private int optionIndex;

    final private String[] options = {
        "Turret Position Testing",
        "Auto Data Persistence Test"
    };

    private final int optionsCount = options.length;

    @Override
    public void runOpMode() throws InterruptedException {

        while (!isStopRequested()) {
            if (gamepad1.dpadLeftWasPressed()) {
                optionIndex = Math.floorMod((optionIndex - 1), optionsCount);
            } else if (gamepad1.dpadRightWasPressed()) {
                optionIndex = Math.floorMod((optionIndex + 1), optionsCount);
            }

            if (gamepad1.xWasReleased()) {
                // Launch currently selected program
                telemetry.addLine(":3");
                telemetry.update();
                sleep (30000);
            }


            telemetry.addLine("This OPMode contains debug tools and testing sub-programs.");
            telemetry.addLine("Use the DPad to select a program, press 'X' to run.");
            telemetry.addLine();
            telemetry.addData("Currently selected:", options[optionIndex]);

            telemetry.update();

        }

        waitForStart();
        while (opModeIsActive()) {

            switch (optionIndex) {
            case 1:
                // Program 1
                sleep(1);
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                break;
            }


        }
    }
}
