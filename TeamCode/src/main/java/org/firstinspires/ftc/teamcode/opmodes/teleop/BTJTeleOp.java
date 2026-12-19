package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robot.BTJRobot;
import org.firstinspires.ftc.teamcode.util.AllianceColor;
import org.firstinspires.ftc.teamcode.util.ScoringElement;

@TeleOp
public class BTJTeleOp extends OpMode {
    final int START_HEADING = 0;
    final double TIME_FOR_LONG_PRESS = 0.5;
    final double TRIGGER_PRESS_THRESHOLD = 0.5;
    double xPressStartTime = 0;
    boolean xPressed = false;
    boolean xEjected = false;


    BTJRobot robot;
    AllianceColor allianceColor = AllianceColor.RED;

    Thread xLongPress = new Thread(new Runnable() {
        @Override
        public void run() {
            double startTime = time;
            while (time - startTime < TIME_FOR_LONG_PRESS) {
                if (gamepad1.xWasReleased()) {
                    if (robot.intake.isActive())
                        robot.intake.deactivate();
                    else
                        robot.intake.activate();
                    break;
                }
            }
            if (!gamepad1.xWasReleased()) {
                robot.intake.eject();
            }
        }
    });

    @Override
    public void init() {
        robot = new BTJRobot(hardwareMap, START_HEADING, allianceColor);
    }

    @Override
    public void start() {
        robot.intake.intakeFromFlower.moveToInitPosition();
        robot.shooter.activate();
    }

    @Override
    public void loop() {
        robot.drive.drive(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);

        if (gamepad1.rightStickButtonWasPressed()) {
            if (robot.drive.isFildoOn())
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


        if (robot.shooter != null) {
            if (gamepad1.yWasPressed()) {
                if (robot.shooter.isActive())
                    robot.shooter.deactivate();
                else
                    robot.shooter.activate();
            }
        }
        if (gamepad1.aWasPressed()) {
            if (robot.shooter.shooterToFlower.isActive())
                robot.shooter.shooterToFlower.activate();
            else
                robot.shooter.shooterToFlower.deactivate();
        }


        if (gamepad1.rightBumperWasPressed()) {
            robot.shooter.setOpeningSize(ScoringElement.POLLEN);
            robot.sorting.setArmsOrder(robot.sorting.rightArm);
        }

        if (gamepad1.leftBumperWasPressed()) {
            robot.shooter.setOpeningSize(ScoringElement.POLLEN);
            robot.sorting.setArmsOrder(robot.sorting.leftArm);
        }

        if (gamepad1.right_trigger > TRIGGER_PRESS_THRESHOLD) {
            robot.shooter.setOpeningSize(ScoringElement.NECTAR);
            robot.sorting.setArmsOrder(robot.sorting.rightArm);
        }

        if (gamepad1.left_trigger > TRIGGER_PRESS_THRESHOLD) {
            robot.shooter.setOpeningSize(ScoringElement.POLLEN);
            robot.sorting.setArmsOrder(robot.sorting.leftArm);
        }


        if (gamepad1.dpadUpWasPressed()) {
            robot.sorting.setArmsOrder(
                    robot.sorting.rightArm,
                    robot.sorting.leftArm,
                    robot.sorting.rightArm,
                    robot.sorting.leftArm
            );
        }

        if (gamepad1.dpadDownWasPressed()) {
            robot.sorting.setArmsOrder(
                    robot.sorting.leftArm,
                    robot.sorting.rightArm,
                    robot.sorting.leftArm,
                    robot.sorting.rightArm
            );
        }

        if (gamepad1.dpadLeftWasPressed()) {
            robot.sorting.setArmsOrder(
                    robot.sorting.leftArm,
                    robot.sorting.leftArm,
                    robot.sorting.rightArm,
                    robot.sorting.rightArm
            );
        }

        if (gamepad1.dpadRightWasPressed()) {
            robot.sorting.setArmsOrder(
                    robot.sorting.rightArm,
                    robot.sorting.rightArm,
                    robot.sorting.leftArm,
                    robot.sorting.leftArm
            );
        }



        robot.update();
    }


    @Override
    public void stop() {
        if (xLongPress.isAlive()) {
            xLongPress.interrupt();
        }



        robot.emergencyStop();
    }
}
