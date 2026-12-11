package org.firstinspires.ftc.teamcode.Core;

public class Intake {

    private Robot robot;
    public Intake(Robot robot){
        this.robot = robot;
    }

    public void runIntake() {
            robot.intakeMotor.setPower(1);
            robot.secondaryIntakeMotor.setPower(1);
    }

    public void runOuttake() {
        robot.stopperServo.setPosition(0.25);
        robot.intakeMotor.setPower(-1);
        robot.secondaryIntakeMotor.setPower(-1);
        robot.stopperServo.setPosition(0.4);
    }

    public void stopIntake() {
        robot.stopperServo.setPosition(1);
        robot.intakeMotor.setPower(0);
        robot.secondaryIntakeMotor.setPower(0);
    }

    //TODO
    /*
    public void flowerBarDown() {
        robot.flowerServo1.setPosition(0);
        robot.flowerServo2.setPosition(0);
    }

    public void flowerBarUp() {
        robot.flowerServo1.setPosition(1);
        robot.flowerServo2.setPosition(1);
    }
     */
}
