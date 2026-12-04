package org.firstinspires.ftc.teamcode.Core;

public class Turret {
    private Robot robot;
    public Turret(Robot robot){
        this.robot = robot;
    }

    public double turretTheta = 0;

    private final int scoringHiveY = 55;
    private final int audienceHiveY = 89;
    private final int scoringHiveX = 55;
    private final int audienceHiveX = 89;
    private int currentHiveX = scoringHiveX;
    private int currentHiveY = scoringHiveY;

    public void switchCurrentHive() {
        if (currentHiveX == scoringHiveX) {
            currentHiveX = audienceHiveX;
            currentHiveY = audienceHiveY;
        } else if (currentHiveX == audienceHiveX) {
            currentHiveX = scoringHiveX;
            currentHiveY = scoringHiveY;
        }
    }

    public double getDistanceY() {
        return currentHiveY - robot.robotPosition.getY();
    }
    public double getDistanceX() {
        return currentHiveX - robot.robotPosition.getX();
    }
    public double getTheta() {
        return Math.atan2(getDistanceY(), getDistanceX());
    }
    public double getTargetTurretAngle() {
        return getTheta() - robot.robotPosition.getHeading();
    }

    public void aim() {
        robot.turretServo.setPosition(turretTheta / 360);
    }
}

