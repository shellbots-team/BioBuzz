package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import static org.firstinspires.ftc.teamcode.Core.Robot.DriveMode.STANDARD_ROBOT_CENTRIC;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Configurable
public class Turret {
    private Robot robot;
    public Turret(Robot robot){
        this.robot = robot;
    }
    private Follower follower;
    private void createFollower() {
        follower = Constants.create(hardwareMap);
    }

    private final double scoringHiveY = 84;
    private final double audienceHiveY = 84;
    private final double scoringHiveX = 51;
    private final double audienceHiveX = 89.75;
    private double currentHiveX = scoringHiveX;
    private double currentHiveY = scoringHiveY;
    public static double fixerValue = 0.623598776;


    public void update() {
        robot.telemetry.addData("Current Hive", currentHiveX);
        getDistanceY();
        getDistanceX();
        getTheta();
        getAim();
        updateCurrentHive();
        lockTurret();
        robot.telemetry.addData("Robt X?", robot.getCurrentPose().x());
        robot.telemetry.addData("Robt Y?", robot.getCurrentPose().y());
        robot.telemetry.addData("Robt Heading?", robot.getCurrentPose().heading());
        robot.telemetry.addData("Target Ang", (getAim()));
    }

    public void updateCurrentHive() {
        if (robot.getCurrentPose().x() > 71) {
            currentHiveX = audienceHiveX;
            currentHiveY = audienceHiveY;
        } else {
            currentHiveX = scoringHiveX;
            currentHiveY = scoringHiveY;
        }
    }
    public double getDistanceY() {
        return currentHiveY - robot.getCurrentPose().y();
    }
    public double getDistanceX() {
        return currentHiveX - robot.getCurrentPose().x();
    }
    public double getTheta() {
        return Math.atan2(getDistanceY(), getDistanceX());
    }
    public double getTargetTurretAngle() {
        return Math.abs(getTheta() - robot.getCurrentPose().heading());
    }
    public double getAim() {
        return ((getTargetTurretAngle() / 5.7595865316));
    }
    public void aim() {
        robot.turretServo.setPosition ((getTargetTurretAngle() - Math.PI) / 5.7595865316);
    }
    public void lockTurret() {
        robot.turretServo.setPosition(0.5);
    }
}


