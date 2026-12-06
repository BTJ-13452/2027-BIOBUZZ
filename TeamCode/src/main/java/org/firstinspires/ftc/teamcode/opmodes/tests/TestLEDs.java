package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.LED;

import org.firstinspires.ftc.teamcode.robot.BTJLEDs;

@Utility
public class TestLEDs extends OpMode {

    BTJLEDs LEDs;

    @Override
    public void init() {
        LEDs = new BTJLEDs(hardwareMap);

    }

    @Override
    public void loop() {
        if (gamepad1.aWasPressed()) {
            LEDs.setColor(BTJLEDs.Color.GREEN);
        }

        if (gamepad1.bWasPressed()) {
            LEDs.setColor(BTJLEDs.Color.RED);
        }
    }
}
