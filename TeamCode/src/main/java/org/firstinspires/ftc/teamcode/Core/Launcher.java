package org.firstinspires.ftc.teamcode.Core;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Configurable
public class Launcher {
    private Robot robot;

    public Launcher(Robot robot) {
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, I, D, F);
        robot.launchMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        this.robot = robot;
    }

    private double revStartTime = 0;
    private double stateStallTime = 0;
    private boolean waiting = false;

    private boolean switchState = false;
    private boolean startLaunch = false;
    private boolean startLaunchNoTurret = false;

    private static double P = 35;
    private static double I = 0;
    private static double D = 0;
    private static double F = 14.4;
    private static double secondSwitchTime = 0;

    private double launchDistance = 0;
    public static double launcherVelocity = 1365;

    public enum LaunchStateNoTurret {
        WAIT,
        LAUNCH
    }
    private LaunchStateNoTurret currentLaunchStateNoTurret = LaunchStateNoTurret.WAIT;

    public enum LaunchState {
        WAIT,
        AIM,
        LAUNCH
    }
    private LaunchState currentLaunchState = LaunchState.WAIT;

    public void update() {
        if (waiting && robot.launchMotor.getVelocity() == launcherVelocity) {
            robot.stopperServo.setPosition(0.25);
            robot.secondaryIntakeMotor.setPower(1);
            waiting = false;
        }

        switch (currentLaunchStateNoTurret) {
            case WAIT:
                if (startLaunchNoTurret) {
                    startLaunchNoTurret = false;
                    launch();
                    currentLaunchStateNoTurret = LaunchStateNoTurret.LAUNCH;
                }
                break;
            case LAUNCH:
                if (robot.opmode.getRuntime() - stateStallTime >= 3) {
                    stopLaunch();
                    currentLaunchStateNoTurret = LaunchStateNoTurret.WAIT;
                }
                break;
        }
        //TODO replace timer in AIM case to limelight checking if the turret is locked on
        switch (currentLaunchState) {
            case WAIT:
                if (startLaunch) {
                    //setLauncherVelocity(getLaunchDistance());
                    startLaunch = false;
                    robot.turret.aim();
                    stateStallTime = robot.opmode.getRuntime();
                    currentLaunchState = LaunchState.AIM;
                }
                break;
            case AIM:
                if (robot.opmode.getRuntime() - stateStallTime >= 0.25) {
                    launch();
                    currentLaunchState = LaunchState.LAUNCH;
                }
                break;
            case LAUNCH:
                if (robot.opmode.getRuntime() - stateStallTime >= 3) {
                    stopLaunch();
                    currentLaunchState = LaunchState.WAIT;
                }
                break;
        }
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, I, D, F);
        robot.launchMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        robot.telemetry.addData("Launcher State", currentLaunchState);
        robot.telemetry.addData("Switch State", switchState);
        robot.telemetry.addData("Start Launch", startLaunch);
        robot.telemetry.addData("State Stall Time", stateStallTime);
    }

    private double getLaunchDistance() {
        return Math.sqrt(robot.turret.getDistanceX() * robot.turret.getDistanceX() + robot.turret.getDistanceY() * robot.turret.getDistanceY());
    }
    private void setLauncherVelocity(double distance) {
        //launcherVelocity = tuning :(
    }

    public void switchStateSwitcherNoTurret() {
        startLaunchNoTurret = true;
    }

    public void switchStateSwitcher() {
        startLaunch = true;
    }
    //allows me to change the state machines from other classes because I couldn't figure out how to do it

    /**
     * sets a timer for the new ball to get pushed back to the transfer servos, then switches the state in the launcher state machine
     */
    //acts as a timer for the launching state machine
    public void launch() {
        robot.stopperServo.setPosition(0.4);
        robot.launchMotor.setVelocity(launcherVelocity);
        waiting = true;
    }

    //this function works with the update function, it sets the motor speed, then allows the update function to go when enough time has passed
    public void stopLaunch() {
        robot.launchMotor.setPower(0);
        robot.secondaryIntakeMotor.setPower(0);
        robot.stopperServo.setPosition(1);
        switchState = false;
    }
}
