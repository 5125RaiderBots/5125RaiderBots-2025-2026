package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.geometry.Pose2d;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.arcrobotics.ftclib.hardware.motors.MotorEx;
import com.arcrobotics.ftclib.kinematics.HolonomicOdometry;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.ejml.equation.IntegerSequence;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.opencv.ColorBlobLocatorProcessor;
import org.firstinspires.ftc.vision.opencv.ColorRange;
import org.firstinspires.ftc.vision.opencv.ImageRegion;
import org.opencv.core.RotatedRect;

import java.util.List;
import java.util.Locale;
import java.util.function.DoubleSupplier;

public class Drive extends SubsystemBase {
    MecanumDrive mecanumDrive;
    IMU gyro;
    Telemetry telemetry;
    String mode = "Field";
    String speed = "Fast";
    MotorEx fLMotor, fRMotor, bLMotor, bRMotor;
    AprilTagProcessor aprilTag;
    ColorBlobLocatorProcessor colorYellow,colorRed,colorBlue;
    ColorBlobLocatorProcessor activeProcessor;
    VisionPortal visionPortal;
    List<AprilTagDetection> detections;
    List<ColorBlobLocatorProcessor.Blob> blobs;
    HolonomicOdometry odometry;
    Motor.Encoder leftEncoder, rightEncoder, centerEncoder;
    double TICK_TO_INCH_ENC;
    double TRACK_WIDTH = 12.5;
    double WHEEL_OFFSET = -6.75;
    double mult = 1;
    double turn = 0;
    double direction = 1;
    double lastKnownFRX = 0, lastKnownDRX =0;
    public enum TargetColor {YELLOW, RED, BLUE}
    public enum Processor {COLOR, TAG}

    public Drive(HardwareMap hwMap, Telemetry telemetry) {

        gyro = hwMap.get(IMU.class, "imu");
        gyro.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, RevHubOrientationOnRobot.UsbFacingDirection.FORWARD)));


        this.fLMotor = new MotorEx(hwMap, "leftFront");
        this.fRMotor = new MotorEx(hwMap, "rightFront");
        this.bLMotor = new MotorEx(hwMap, "leftBack");
        this.bRMotor = new MotorEx(hwMap, "rightBack");

        this.fLMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        this.fRMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        this.bLMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        this.bRMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        TICK_TO_INCH_ENC = 3 * (48 / 25.4) / 2000;

        leftEncoder = bLMotor.encoder.setDistancePerPulse(TICK_TO_INCH_ENC);
        rightEncoder = fLMotor.encoder.setDistancePerPulse(TICK_TO_INCH_ENC);
        centerEncoder = bRMotor.encoder.setDistancePerPulse(TICK_TO_INCH_ENC);

        rightEncoder.setDirection(Motor.Direction.REVERSE);

        odometry = new HolonomicOdometry(leftEncoder::getDistance, rightEncoder::getDistance, centerEncoder::getDistance, TRACK_WIDTH, WHEEL_OFFSET);

        mecanumDrive = new MecanumDrive(fLMotor, fRMotor, bLMotor, bRMotor);

        aprilTag = new AprilTagProcessor.Builder().setCameraPose(
                        new Position(DistanceUnit.INCH,0,9,0,0),
                        new YawPitchRollAngles(AngleUnit.DEGREES,0,0,0,0)).build();

        colorYellow = new ColorBlobLocatorProcessor.Builder().setTargetColorRange(ColorRange.YELLOW).setRoi(ImageRegion.entireFrame()).setContourMode(ColorBlobLocatorProcessor.ContourMode.EXTERNAL_ONLY).build();
        colorRed = new ColorBlobLocatorProcessor.Builder().setTargetColorRange(ColorRange.RED).setRoi(ImageRegion.entireFrame()).setContourMode(ColorBlobLocatorProcessor.ContourMode.EXTERNAL_ONLY).build();
        colorBlue = new ColorBlobLocatorProcessor.Builder().setTargetColorRange(ColorRange.BLUE).setRoi(ImageRegion.entireFrame()).setContourMode(ColorBlobLocatorProcessor.ContourMode.EXTERNAL_ONLY).build();

       visionPortal = new VisionPortal.Builder()
                .enableLiveView(false)
                .setCamera(hwMap.get(WebcamName.class, "Webcam 1"))
                .addProcessors(aprilTag,colorYellow,colorBlue,colorRed).build();

       visionPortal.setProcessorEnabled(aprilTag, true);

       visionPortal.setProcessorEnabled(colorBlue,false);
       visionPortal.setProcessorEnabled(colorRed,false);
       visionPortal.setProcessorEnabled(colorYellow,false);

       activeProcessor = colorYellow;
       visionPortal.setProcessorEnabled(activeProcessor,false);
       visionPortal.close();


       this.telemetry = telemetry;

    }

    @Override
    public void periodic() {
        //blobs = activeProcessor.getBlobs();

        getGeneralTelem();
        //getAprilTagTelem();
        //getColorTelem();


        //telemetry.addData("FYaw", getFieldYaw());
        //telemetry.addData("DYaw",getDriverYaw());
        telemetry.addData("Pose", getPose());
       // telemetry.addData("Yodom", getOdomX());
        telemetry.update();

       //updateOdom();
    }

    public void updateOdom() {
        detections= aprilTag.getDetections();
        if (!detections.isEmpty()) {
            AprilTagDetection detection = detections.get(0);
            if (detection.metadata != null) {
                double x, y, rx;
                if (detection.id == 11) {
                    x = Constants.Tag11X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag11Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag11RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(x, y, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                } else if (detection.id == 12) {
                    x = Constants.Tag12X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag12Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag12RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(y, x, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                } else if (detection.id == 13) {
                    x = Constants.Tag13X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag13Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag13RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(x, y, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                } else if (detection.id == 14) {
                    x = Constants.Tag14X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag14Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag14RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(x, y, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                } else if (detection.id == 15) {
                    x = Constants.Tag15X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag15Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag15RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(y, x, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                } else if (detection.id == 16) {
                    x = Constants.Tag16X - detection.ftcPose.x - Constants.CamX;
                    y = Constants.Tag16Y - detection.ftcPose.y - Constants.CamY;
                    rx = Constants.Tag16RX + detection.ftcPose.yaw;
                    lastKnownFRX = rx;
                    rx = Math.toRadians(rx);
                    specialReset();

                    odometry.updatePose(new com.arcrobotics.ftclib.geometry.Pose2d(x, y, new com.arcrobotics.ftclib.geometry.Rotation2d(rx)));
                }
            }
        } else odometry.updatePose();
    }



    public void getGeneralTelem() {
        telemetry.addLine(mode + " Centric Drive");
        telemetry.addLine(speed);
        telemetry.addData("Yaw", getFieldYaw());
        telemetry.addData("c", getCEnc().getAsDouble());
        telemetry.addData("r", getREnc().getAsDouble());
        telemetry.addData("l", getLEnc().getAsDouble());
    }

    public void getAprilTagTelem() {
        detections = aprilTag.getDetections();
        telemetry.addData("# AprilTags Detected", detections.size());
        for (AprilTagDetection detection : detections) {
            if (detection.metadata != null) {
                telemetry.addLine(String.format(Locale.US, "\n==== (ID %d) %s", detection.id, detection.metadata.name));
                telemetry.addLine(String.format(Locale.US, "XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
                telemetry.addLine(String.format(Locale.US, "PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
                telemetry.addLine(String.format(Locale.US, "RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
            }
        }
    }
    public void getColorTelem(){

        telemetry.addLine(" Area Density Aspect  Center");
        for(ColorBlobLocatorProcessor.Blob blob : blobs) {
            RotatedRect boxFit = blob.getBoxFit();
            telemetry.addLine(String.format(Locale.US,"%5d  %4.2f   %5.2f  (%3d,%3d)", blob.getContourArea(), blob.getDensity(), blob.getAspectRatio(), (int) boxFit.center.x, (int) boxFit.center.y));
        }
    }

    public double getFieldYaw() {
        return gyro.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    public double getDriverYaw(){
        return gyro.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES)+lastKnownDRX;
    }

    public void robotCentricDrive(double x, double y, double rx) {
        mecanumDrive.driveRobotCentric(x * mult * direction, y * mult * direction, rx * mult * direction);
        mode = "Robot";
    }

    public void fieldCentricDrive(double x, double y, double rx) {
        mecanumDrive.driveFieldCentric(x * mult * direction, y * mult * direction, rx * mult * direction, getOdomRX());
        mode = "Field";
    }

    public void setMult(double m) {
        mult = m;
        speed = (mult<1) ? "Slow":"Fast";
    }

    public void setTurn(double t) {
        turn = t;
    }

    public void setDirection(double d) {
        direction = d;
    }

    public DoubleSupplier getLEnc() {
        return (leftEncoder::getDistance);
    }

    public DoubleSupplier getREnc() {
        return (rightEncoder::getDistance);
    }

    public DoubleSupplier getCEnc() {
        return (centerEncoder::getDistance);
    }

    public void stop() {
        mecanumDrive.stop();
    }

    public void resetEncoders() {
        fLMotor.resetEncoder();
        fRMotor.resetEncoder();
        bLMotor.resetEncoder();
        bRMotor.resetEncoder();
    }

    public void resetGyro() {
        gyro.resetYaw();
    }

    public void specialReset(){
        lastKnownDRX = gyro.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
        gyro.resetYaw();
        resetEncoders();
    }

    public void setActiveProcessor(Processor p, boolean b) {
        if ((p == Processor.COLOR)) {
            visionPortal.setProcessorEnabled(activeProcessor, b);
        } else {
            visionPortal.setProcessorEnabled(aprilTag, b);
        }
    }

    public double getOdomX(){
        return odometry.getPose().getX();
    }

    public double getOdomY(){
        return odometry.getPose().getY();
    }

    public double getOdomRX(){return -Math.toDegrees (odometry.getPose().getHeading());}

    public Pose2d getPose(){
        return odometry.getPose();
    }

    public void setStreamOff(boolean b){
        if (b) {
            visionPortal.stopStreaming();
        } else {
            visionPortal.resumeStreaming();
        }
    }

    public void setProcessorColor(TargetColor c){
        if (c==TargetColor.RED){
            activeProcessor=colorRed;
        }else if (c==TargetColor.BLUE){
            activeProcessor=colorBlue;
        }else {
            activeProcessor=colorYellow;
        }

    }

    public double getSpecX(){
       return blobs.get(0).getBoxFit().center.x;
    }

    public double getSpecY(){
        return blobs.get(0).getBoxFit().center.y;
    }

    public boolean inIntakeRange(){
        return Math.abs(Math.abs((getSpecX())-Math.abs(0))) < 50 && Math.abs(Math.abs((getSpecY())-Math.abs(0))) < 50;
    }


}