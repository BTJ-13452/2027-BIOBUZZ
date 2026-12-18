package org.firstinspires.ftc.teamcode.util.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.util.BTJConfiguration;
import org.firstinspires.ftc.teamcode.util.BTJDirections;

public class Constants {
    public static MecanumConfig driveConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set(BTJConfiguration.FRONT_LEFT_WHEEL_NAME);
                c.backLeftName.set(BTJConfiguration.BACK_LEFT_WHEEL_NAME);
                c.frontRightName.set(BTJConfiguration.FRONT_RIGHT_WHEEL_NAME);
                c.backRightName.set(BTJConfiguration.BACK_RIGHT_WHEEL_NAME);
                c.frontLeftDirection.set(BTJDirections.FRONT_LEFT_WHEEL_DIRECTION);
                c.backLeftDirection.set(BTJDirections.BACK_LEFT_WHEEL_DIRECTION);
                c.frontRightDirection.set(BTJDirections.FRONT_RIGHT_WHEEL_DIRECTION);
                c.backRightDirection.set(BTJDirections.BACK_RIGHT_WHEEL_DIRECTION);
                c.manualBrakeMode.set(true);
            }
    );


    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(-5.378061129352239);
        c.yPodOffset.set(12.508492056779035);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.323841231339021);
                Controller secondaryTranslationalForward = Controller.proportional(0.11965068178269868);
                Controller primaryTranslationalLateral = Controller.proportional(0.6194725647736148);
                Controller secondaryTranslationalLateral = Controller.proportional(0.2288785600720661);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.009041157172042668));
                c.brake.set(Controller.proportionalFeedforward(0.007684983596236267));

                c.headingFeedback.set(Controller.proportional(7.807604491849261));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06554343410991453, 0.006893455439406117));

                c.linearBrakeCoefficients.set(Matrix.diag(0.13673821905221145, 0.06886718057400171));
                c.quadraticBrakeCoefficients.set(Matrix.diag(9.378790846490199E-4, 0.001326627732017436));

                c.maxAchievableForwardVelocity.set(101.17118890487194);
                c.maxAchievableStrafeVelocity.set(80.80875350781163);
                c.naturalForwardDeceleration.set(52.51839370150041);
                c.naturalStrafeDeceleration.set(101.08967464504751);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)
        );
    }
}