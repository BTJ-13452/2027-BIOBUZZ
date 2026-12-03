package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.Intake;

@Utility
public class TestFlowerIntake extends OpMode {
    Intake intake;

    @Override
    public void init() {
         intake=new Intake(hardwareMap);
    }

    @Override
    public void loop() {
        if(gamepad1.aWasPressed()){
            intake.intakeFromFlower.activate();
        }

        if (gamepad1.bWasPressed()) {
            intake.deactivate();
        }

    }
}
