package org.firstinspires.ftc.teamcode.Systems;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class SubDrivetrain {

    private final GoBildaPinpointDriver pinpoint;

    private double offset;
    private double pow = 1;

    private static final double FULL_SPEED = 1;
    private static final double SLOW_SPEED = 0.7;
    private static final double CRAWL_SPEED = 0.3;

    public SubDrivetrain(HardwareMap hardwareMap, final double offsetIMU) {

        // Motor Definitions
        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class, "backRight");
        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");

        // Directions
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        // Zero Power Behavior
        frontRight.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        frontLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        // Run Modes
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        offset = offsetIMU;

    }


    public void drive(double x, double y, double r, boolean fieldCentric) {

        double angle = getIMU();

        double xRelative = fieldCentric ? (x * Math.cos(-angle) - y * Math.sin(-angle)) : x;
        double yRelative = fieldCentric ? (y * Math.cos(-angle) + x * Math.sin(-angle)) : y;

    }

    // Global speed adjustments, can be called from any TeleOP and some Autos. Does not persist.
    public void fullPow() {
        pow = FULL_SPEED;
    }

    public void slowPow() {
        pow = SLOW_SPEED;
    }

    public void crawlPow() {
        pow = CRAWL_SPEED;
    }

    public void customPow(double customPower) {
        pow = customPower;
    }

    // IMU methods
    public double getIMU() {
        // TODO: See if pinpoint.update() needs calling here
        pinpoint.update();
        return pinpoint.getHeading(AngleUnit.RADIANS) - offset;
    }

    public double getRawIMU() {
        // TODO: See if pinpoint.update() needs calling here
        pinpoint.update();
        return pinpoint.getHeading(AngleUnit.RADIANS);
    }

    public void resetIMU() {
        offset = 0;
    } // TODO: Might need to change this to Math.PI/2 or something similar. Need to double check how PinPoint handles angles.


}
