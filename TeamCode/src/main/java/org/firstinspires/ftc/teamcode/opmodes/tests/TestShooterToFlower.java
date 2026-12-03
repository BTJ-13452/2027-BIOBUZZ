package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.Shooter;
import org.firstinspires.ftc.teamcode.util.AllianceColor;


@Utility
public class TestShooterToFlower extends OpMode {

    Shooter shooter;

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap, AllianceColor.BLUE);
    }

    @Override
    public void loop() {
        if (gamepad1.yWasPressed())
            shooter.activate();
        if
        (gamepad1.xWasPressed())
            shooter.deactivate();
        if (gamepad1.aWasPressed())
            shooter.shooterToFlower.activate();
        if (gamepad1.bWasPressed())
            shooter.shooterToFlower.deactivate();


        telemetry.addData("Flower", shooter.shooterToFlower.toString());
        telemetry.update();
    }
}