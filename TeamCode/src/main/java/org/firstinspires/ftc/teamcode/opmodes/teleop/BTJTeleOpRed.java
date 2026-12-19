package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.teleop.BTJTeleOp;
import org.firstinspires.ftc.teamcode.robot.BTJRobot;
import org.firstinspires.ftc.teamcode.robot.Shooter;
import org.firstinspires.ftc.teamcode.util.AllianceColor;

@TeleOp
public class BTJTeleOpRed extends BTJTeleOp {

    @Override
    public void init() {
        allianceColor = AllianceColor.RED;
        super.init();
    }
}