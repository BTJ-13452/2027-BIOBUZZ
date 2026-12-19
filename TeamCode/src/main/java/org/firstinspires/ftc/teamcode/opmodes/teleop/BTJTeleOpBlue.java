package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.util.AllianceColor;

@TeleOp
public class BTJTeleOpBlue extends BTJTeleOp {

    @Override
    public void init() {
        allianceColor = AllianceColor.BLUE;
        super.init();
    }
}