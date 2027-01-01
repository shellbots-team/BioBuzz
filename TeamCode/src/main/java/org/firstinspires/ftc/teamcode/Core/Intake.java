package org.firstinspires.ftc.teamcode.Core;

public class Intake {

    private Robot robot;
    public Intake(Robot robot){
        this.robot = robot;
    }

    private boolean flowerBarUp = true;
    private boolean flowerBarDown = false;

    public void runIntake() {
            robot.intakeMotor.setPower(1);
            robot.secondaryIntakeMotor.setPower(1);
    }

    public void runOuttake() {
        robot.intakeMotor.setPower(-1);
    }

    public void runEmergencyOuttake() {
        robot.stopperServo.setPosition(0.25);
        robot.intakeMotor.setPower(-1);
        robot.secondaryIntakeMotor.setPower(-1);
        robot.stopperServo.setPosition(0.45);
    }

    public boolean stopIntake() {
        robot.stopperServo.setPosition(1);
        robot.intakeMotor.setPower(0);
        robot.secondaryIntakeMotor.setPower(0);
        return true;
    }

    public void flowerBarDown() {
        robot.flowerServo1.setPosition(0);
        robot.flowerServo2.setPosition(1);
        flowerBarUp = false;
        flowerBarDown = true;
    }
    public void flowerBarUp() {
        robot.flowerServo1.setPosition(1);
        robot.flowerServo2.setPosition(0);
        flowerBarUp = true;
        flowerBarDown = false;
    }

    public boolean barDown() {
        if (flowerBarDown = true) {
            return true;
        } else {
            return false;
        }
    }
    public boolean barUp() {
        if (flowerBarUp = true) {
            return true;
        } else {
            return false;
        }
    }
}
