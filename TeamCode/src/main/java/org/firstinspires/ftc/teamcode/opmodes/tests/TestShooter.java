package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.robot.Shooter;
import org.firstinspires.ftc.teamcode.util.AllianceColor;
import org.firstinspires.ftc.teamcode.util.ScoringElement;

@Utility

public class TestShooter extends OpMode {
    Shooter shooter;

    double hoodAngle = 0;
    int nectarPos = 1;
    double pollenPos = 0;

    double changeAmountForPollen = 0;
    double changeAmountForNectar = 0;


    @Override
    public void init() {
        shooter = new Shooter(hardwareMap, AllianceColor.BLUE);
    }

    @Override
    public void loop() {
        shooter.activate();
        if (gamepad1.xWasPressed()){
            shooter.setOpeningSize(ScoringElement.NECTAR);
        }

        if (gamepad1.bWasPressed()){
            shooter.setOpeningSize(ScoringElement.POLLEN);
        }

        if (gamepad1.yWasPressed()){
            shooter.setAngle(hoodAngle + 0.1);
        }

        if (gamepad1.aWasPressed()){
            shooter.setAngle(hoodAngle - 0.1);
        }

        if (gamepad1.dpad_left){
            changeAmountForPollen = changeAmountForPollen - 0.1;
        }

        if (gamepad1.dpad_right){
            changeAmountForPollen = changeAmountForPollen + 0.1;
        }

        if (gamepad1.dpad_up){
            changeAmountForNectar = changeAmountForNectar - 0.1;
        }

        if (gamepad1.dpad_down){
            changeAmountForNectar = changeAmountForNectar + 0.1;
        }

        if (gamepad1.xWasPressed()){
            shooter.changeOpeningSizeForNectar(ScoringElement.NECTAR,changeAmountForNectar);
        }
        if (gamepad1.bWasPressed()){
            shooter.changeOpeningSizeForPollen(ScoringElement.POLLEN,changeAmountForPollen);
        }

        telemetry.addData("Shooter: ", shooter.toString());
        telemetry.addData("Hood angle: ", hoodAngle);
        telemetry.addData("Opening size:" , shooter.getOpeningSize());
        telemetry.update();
    }
}