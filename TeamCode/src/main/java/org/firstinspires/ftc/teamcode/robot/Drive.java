package org.firstinspires.ftc.teamcode.robot;

import org.firstinspires.ftc.teamcode.util.BTJSystem;

public abstract class Drive implements BTJSystem {

    protected static final double ROTATION_SENSITIVITY = 1.0;

    protected boolean isFieldoOn = false;

    public void deactivateFieldo() {
        isFieldoOn = false;
    }

    public void activateFieldo() {
        isFieldoOn = true;
    }

    public boolean isFieldoOn() {
        return isFieldoOn;
    }

    public abstract void drive(double x, double y, double r);
    public abstract void resetFieldo();

    @Override
    public abstract void emergencyStop();

    @Override
    public abstract String toString();
}