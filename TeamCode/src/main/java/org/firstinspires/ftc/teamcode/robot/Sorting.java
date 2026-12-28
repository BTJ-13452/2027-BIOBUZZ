package org.firstinspires.ftc.teamcode.robot;

import static android.os.SystemClock.sleep;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.util.BTJConfiguration;
import org.firstinspires.ftc.teamcode.util.BTJDirections;
import org.firstinspires.ftc.teamcode.util.BTJSystem;
import org.firstinspires.ftc.teamcode.util.BasicSystem;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.opencv.ImageRegion;
import org.firstinspires.ftc.vision.opencv.PredominantColorProcessor;

import java.util.LinkedList;
import java.util.Queue;

public class Sorting implements BTJSystem {
    public enum ScoringElement {
        POLLEN,
        RED_NECTAR,
        BLUE_NECTAR,
        NONE
    }

    final double SORTING_ARM_RIGHT_LOADING_POSITION = 1;
    final double SORTING_ARM_LEFT_LOADING_POSITION = 1;
    final double SORTING_ARM_RIGHT_DEFAULT_POSITION = 0;
    final double SORTING_ARM_LEFT_DEFAULT_POSITION = 0;

    public Arm rightArm;
    public Arm leftArm;
    PredominantColorProcessor colorProcessorRightFront;
    PredominantColorProcessor colorProcessorLeftFront;
    PredominantColorProcessor colorProcessorRightBack;
    PredominantColorProcessor colorProcessorLeftBack;
    Queue<Arm> armsOrder = new LinkedList<>();

    boolean isOpModeActive;
    Thread repeatedlyUpdateScoringElements = new Thread(new Runnable() {
        @Override
        public void run() {
            while (isOpModeActive) {
                updateScoringElements();
            }
        }
    });

    public Sorting(HardwareMap hardwareMap) {
        rightArm = new Arm(hardwareMap,
                BTJConfiguration.SORTING_SERVO_RIGHT_ARM_NAME,
                BTJDirections.SORTING_SERVO_RIGHT_ARM_DIRECTION,
                SORTING_ARM_RIGHT_LOADING_POSITION,
                SORTING_ARM_RIGHT_DEFAULT_POSITION);

        leftArm = new Arm(hardwareMap,
                BTJConfiguration.SORTING_SERVO_LEFT_ARM_NAME,
                BTJDirections.SORTING_SERVO_LEFT_ARM_DIRECTION,
                SORTING_ARM_LEFT_LOADING_POSITION,
                SORTING_ARM_LEFT_DEFAULT_POSITION);

        colorProcessorRightFront = new PredominantColorProcessor.Builder()
                .setRoi(ImageRegion.asUnityCenterCoordinates(-0.1, 0.1, 0.1, -0.1))
                .setSwatches(
                        PredominantColorProcessor.Swatch.RED,
                        PredominantColorProcessor.Swatch.BLACK,
                        PredominantColorProcessor.Swatch.BLUE,
                        PredominantColorProcessor.Swatch.GREEN,
                        PredominantColorProcessor.Swatch.YELLOW,
                        PredominantColorProcessor.Swatch.PURPLE,
                        PredominantColorProcessor.Swatch.WHITE)
                .build();

        colorProcessorLeftFront = new PredominantColorProcessor.Builder()
                .setRoi(ImageRegion.asUnityCenterCoordinates(-0.1, 0.1, 0.1, -0.1))
                .setSwatches(
                        PredominantColorProcessor.Swatch.RED,
                        PredominantColorProcessor.Swatch.BLACK,
                        PredominantColorProcessor.Swatch.BLUE,
                        PredominantColorProcessor.Swatch.GREEN,
                        PredominantColorProcessor.Swatch.YELLOW,
                        PredominantColorProcessor.Swatch.PURPLE,
                        PredominantColorProcessor.Swatch.WHITE)
                .build();

        colorProcessorRightBack = new PredominantColorProcessor.Builder()
                .setRoi(ImageRegion.asUnityCenterCoordinates(-0.1, 0.1, 0.1, -0.1))
                .setSwatches(
                        PredominantColorProcessor.Swatch.RED,
                        PredominantColorProcessor.Swatch.BLACK,
                        PredominantColorProcessor.Swatch.BLUE,
                        PredominantColorProcessor.Swatch.GREEN,
                        PredominantColorProcessor.Swatch.YELLOW,
                        PredominantColorProcessor.Swatch.PURPLE,
                        PredominantColorProcessor.Swatch.WHITE)
                .build();

        colorProcessorLeftBack = new PredominantColorProcessor.Builder()
                .setRoi(ImageRegion.asUnityCenterCoordinates(-0.1, 0.1, 0.1, -0.1))
                .setSwatches(
                        PredominantColorProcessor.Swatch.RED,
                        PredominantColorProcessor.Swatch.BLACK,
                        PredominantColorProcessor.Swatch.BLUE,
                        PredominantColorProcessor.Swatch.GREEN,
                        PredominantColorProcessor.Swatch.YELLOW,
                        PredominantColorProcessor.Swatch.PURPLE,
                        PredominantColorProcessor.Swatch.WHITE)
                .build();

        new VisionPortal.Builder()
                .addProcessor(colorProcessorRightFront)
                .addProcessor(colorProcessorLeftFront)
                .addProcessor(colorProcessorRightBack)
                .addProcessor(colorProcessorLeftBack)
                .setCameraResolution(new Size(640, 480))
                .setCamera(hardwareMap.get(WebcamName.class, BTJConfiguration.SORTING_CAMERA))
                .enableLiveView(true)
                .build();

        isOpModeActive = true;
    }

    public void setArmsOrder(Arm... arms) {
        armsOrder.clear();
        for (Arm arm : arms) {
            armsOrder.add(arm);
        }
    }

    public void updateScoringElements() {
        rightArm.frontScoringElement = getScoringElement(colorProcessorRightFront);
        rightArm.backScoringElement = getScoringElement(colorProcessorRightBack);
        leftArm.frontScoringElement = getScoringElement(colorProcessorLeftFront);
        leftArm.backScoringElement = getScoringElement(colorProcessorLeftBack);
    }

    private ScoringElement getScoringElement(PredominantColorProcessor colorProcessor) {
        PredominantColorProcessor.Result result = colorProcessor.getAnalysis();
        switch (result.closestSwatch) {
            case RED:
                return ScoringElement.RED_NECTAR;
            case BLUE:
                return ScoringElement.BLUE_NECTAR;
            case YELLOW:
                return ScoringElement.POLLEN;
            default:
                return ScoringElement.NONE;
        }

    }


    @Override
    public void update() {
        if (!rightArm.isActive() && !leftArm.isActive() && !armsOrder.isEmpty()) {
            Arm nextArm = armsOrder.poll();
            if (nextArm != null) {
                nextArm.scoringElementLift.run();
            }
        }
    }

    @Override
    public void emergencyStop() {
        isOpModeActive = false;
    }

    @Override
    public String toString() {
        return "Right arm: " + "\n" +
                rightArm.toString() + "\n" +
                "Left arm: " + "\n" +
                leftArm.toString();
    }

    public class Arm implements BasicSystem {
        final int WAIT_FOR_ELEMENT_TO_SHOOT = 1000;
        final int WAIT_FOR_ARM_TO_GET_TO_REST_POSITION = 500;

        Servo servoArm;
        public ScoringElement frontScoringElement;
        public ScoringElement backScoringElement;
        double loadingPosition;
        double defaultPosition;

        Thread scoringElementLift = new Thread(new Runnable() {
            @Override
            public void run() {
                activate();
                sleep(WAIT_FOR_ELEMENT_TO_SHOOT);
                deactivate();
                sleep(WAIT_FOR_ARM_TO_GET_TO_REST_POSITION);
            }
        });


        public Arm(HardwareMap hardwareMap, String servoName, Servo.Direction servoDirection, double loadingPosition, double defaultPosition) {
            servoArm = hardwareMap.servo.get(servoName);
            servoArm.setDirection(servoDirection);

            this.loadingPosition = loadingPosition;
            this.defaultPosition = defaultPosition;

            frontScoringElement = ScoringElement.NONE;
            backScoringElement = ScoringElement.NONE;

            deactivate();
        }


        @Override
        public void activate() {
            servoArm.setPosition(loadingPosition);
        }

        @Override
        public void deactivate() {
            servoArm.setPosition(defaultPosition);
        }

        @Override
        public boolean isActive() {
            return servoArm.getPosition() == loadingPosition && !scoringElementLift.isAlive();
        }

        @Override
        public String toString() {
            return "Is active: " + isActive() + "\n" +
                    "Front scoring element: " + frontScoringElement + "\n" +
                    "Back scoring element: " + backScoringElement;
        }
    }

}
