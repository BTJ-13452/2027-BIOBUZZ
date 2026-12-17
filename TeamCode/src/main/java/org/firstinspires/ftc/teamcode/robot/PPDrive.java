package org.firstinspires.ftc.teamcode.robot;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.util.BTJSystem;
import org.firstinspires.ftc.teamcode.util.pedro.Constants;

public class PPDrive extends Drive{


    private Follower follower;


    public PPDrive(HardwareMap hardwareMap, double heading, boolean isFildoOn) {
        follower = Constants.create(hardwareMap);

        isFieldoOn = isFildoOn;

        heading = Math.toDegrees(follower.pose().heading());

    }

    @Override
    public void drive(double x, double y, double r) {
        if (isFieldoOn) {
            ManualDrive.driveOrHold(follower, ManualDrive.fieldCentric(x, y, r, follower.pose().heading()));
        } else {
            ManualDrive.driveOrHold(follower, x, y, r);
        }
        follower.update();
    }

    @Override
    public void resetFieldo() {
        follower.setHeading(0);
    }

    @Override
    public void emergencyStop() {
        follower.stop();
    }

    @Override
    public String toString() {
        return "Position: " + follower.pose().toString();
    }
}
