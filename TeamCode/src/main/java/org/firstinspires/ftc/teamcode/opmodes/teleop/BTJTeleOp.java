package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.robot.BTJRobot;
import org.firstinspires.ftc.teamcode.util.AllianceColor;
import org.firstinspires.ftc.teamcode.util.ScoringElement;

public class BTJTeleOp extends OpMode {
    ScoringElement currentScoringElement = ScoringElement.POLLEN;
    final int START_HEADING = 0;
    final double TIME_FOR_LONG_PRESS = 0.5;
    final double TRIGGER_PRESS_THRESHOLD = 0.5;
    double xPressStartTime = 0;
    double SHOOTER_POWERS_OFFSET_AMOUNT = 0.05;
    double SHOOTER_POSITION_OFFSET_AMOUNT =0.017;
    boolean xPressed = false;
    boolean xEjected = false;

    BTJRobot robot;
    AllianceColor allianceColor;

    @Override
    public void init() {
        robot = new BTJRobot(hardwareMap, START_HEADING, allianceColor);
        robot.intake.intakeFromFlower.moveToInitPosition();
        robot.shooter.shooterToFlower.MoveToInitPosition();
//        robot.turret.aimToTarget();

    }

    @Override
    public void start() {
        robot.shooter.activate();
    }

    @Override
    public void loop() {
        //  robot.turret.aimToTarget();
        robot.drive.drive(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);


        if (gamepad1.rightStickButtonWasPressed()) {
            if (robot.drive.isFieldoOn())
                robot.drive.deactivateFieldo();
            else
                robot.drive.activateFieldo();
        }

        if (gamepad1.xWasPressed()) {
            xPressStartTime = time;
            xPressed = true;
            xEjected = false;
        }

        if (xPressed) {
            if (gamepad1.xWasReleased()) {
                if (!xEjected) {
                    if (robot.intake.isActive())
                        robot.intake.deactivate();
                    else
                        robot.intake.activate();
                }
                xPressed = false;
            } else if (!xEjected && (time - xPressStartTime >= TIME_FOR_LONG_PRESS)) {
                robot.intake.eject();
                xEjected = true;
            }
        }

        if (gamepad1.bWasPressed()) {
            if (robot.intake.intakeFromFlower.isActive())
                robot.intake.intakeFromFlower.deactivate();
            else
                robot.intake.intakeFromFlower.activate();
        }

        if (gamepad1.yWasPressed()) {
            currentScoringElement = (currentScoringElement == ScoringElement.POLLEN)
                    ? ScoringElement.NECTAR
                    : ScoringElement.POLLEN;
            if (robot.shooter != null) {
                robot.shooter.setOpeningSize(currentScoringElement);
            }
        }

        if (gamepad1.aWasPressed()) {
            if (robot.shooter.shooterToFlower.isActive())
                robot.shooter.shooterToFlower.deactivate();
            else
                robot.shooter.shooterToFlower.activate();
        }

        if (gamepad1.rightBumperWasPressed()) {
            robot.sorting.setArmsOrder(robot.sorting.rightArm);
        }

        if (gamepad1.leftBumperWasPressed()) {
            robot.sorting.setArmsOrder(robot.sorting.leftArm);
        }

        if (gamepad1.right_trigger > TRIGGER_PRESS_THRESHOLD) {
            if (robot.shooter != null) robot.shooter.setOpeningSize(ScoringElement.NECTAR);
            robot.sorting.setArmsOrder(robot.sorting.rightArm);
        }

        if (gamepad1.left_trigger > TRIGGER_PRESS_THRESHOLD) {
            if (robot.shooter != null) robot.shooter.setOpeningSize(ScoringElement.POLLEN);
            robot.sorting.setArmsOrder(robot.sorting.leftArm);
        }

        if (gamepad1.dpadDownWasPressed()) {
            robot.shooter.hoodAngle -= SHOOTER_POSITION_OFFSET_AMOUNT;
            if (robot.shooter.SHOOTER_MIN_ANGLE > robot.shooter.hoodAngle)
                robot.shooter.hoodAngle = robot.shooter.SHOOTER_MIN_ANGLE;
            robot.shooter.setAngle(robot.shooter.hoodAngle);
        }

        if (gamepad1.dpadUpWasPressed()) {
            robot.shooter.hoodAngle += SHOOTER_POSITION_OFFSET_AMOUNT;
            if (robot.shooter.SHOOTER_MAX_ANGLE < robot.shooter.hoodAngle)
                robot.shooter.hoodAngle = robot.shooter.SHOOTER_MAX_ANGLE;
            robot.shooter.setAngle(robot.shooter.hoodAngle);
        }

        if (gamepad1.dpadRightWasPressed()) {
            robot.shooter.shooterPower += SHOOTER_POWERS_OFFSET_AMOUNT;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            robot.shooter.shooterPower -= SHOOTER_POWERS_OFFSET_AMOUNT;
        }

        robot.update();

        telemetry.addData("ShooterAngle: ", robot.shooter.hoodAngle);
        telemetry.addLine(robot.shooter.toString());
        telemetry.update();
    }



    @Override
    public void stop() {
        robot.emergencyStop();
    }
}