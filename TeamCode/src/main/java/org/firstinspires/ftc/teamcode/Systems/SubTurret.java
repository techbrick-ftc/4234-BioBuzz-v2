package org.firstinspires.ftc.teamcode.Systems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class SubTurret {
    public static void turretTo(double Angle, HardwareMap hardwareMap) {
        Servo Turret;
        Turret = hardwareMap.get(Servo.class, "turret");
        Turret.setPosition(Math.min(Math.max(Angle / 327.2727272728 + 0.5, 0),1));
        // :3
    }
}

