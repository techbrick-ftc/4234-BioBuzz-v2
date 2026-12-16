package org.firstinspires.ftc.teamcode.TeleOP;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "TeleOP Main")
public class TeleOPMain extends LinearOpMode {

    // Drive variables
    double xPow = 0;
    double yPow = 0;
    double rPow = 0;

    // SubSystem declarations


    @Override
    public void runOpMode() throws InterruptedException {





        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {

        }


    }
}
