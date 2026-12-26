package org.firstinspires.ftc.teamcode.robot;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;

public class PPDrive extends Drive {

    private Follower follower;

    public PPDrive(HardwareMap hardwareMap, double heading, boolean isFieldoOn) {
        this.follower = Constants.create(hardwareMap);
        this.isFieldoOn = isFieldoOn;
        if (this.follower != null) {
            this.follower.setHeading(Math.toRadians(heading));
        }
    }

    @Override
    public void drive(double x, double y, double r) {
        r *= ROTATION_SENSITIVITY;

        // Pedro Pathing expects (forward, lateral, turn) -> (y, x, r)
        if (isFieldoOn) {
            ManualDrive.driveOrHold(follower, ManualDrive.fieldCentric(y, x, r, follower.pose().heading()));
        } else {
            ManualDrive.driveOrHold(follower, y, x, r);
        }
    }

    @Override
    public void update() {
        if (follower != null) {
            follower.update();
        }
    }

    @Override
    public void resetFieldo() {
        if (follower != null) {
            follower.setHeading(0);
        }
    }

    @Override
    public void emergencyStop() {
        if (follower != null) {
            follower.stop();
        }
    }

    @Override
    public String toString() {
        return "Position: " + follower.pose().toString();
    }
}
