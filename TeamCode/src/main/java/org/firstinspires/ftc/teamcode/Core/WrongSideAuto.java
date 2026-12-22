package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.BACKWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.FORWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.RIGHT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_RIGHT;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(group = "Core", name = "WrongSide")
public class WrongSideAuto extends LinearOpMode {
    private Robot robot;
    private AutonomousPLUS auto;

    public static final String ALLIANCE_KEY = "Alliance";

    private boolean launching = false;
    private double launchStartTime = 0;

    public void runOpMode() {

        robot = new Robot(hardwareMap, telemetry, this);
        auto = new AutonomousPLUS(robot);

        while (opModeInInit()) {
            // This is the equivalent of init_loop(). It will repeat until the play button is
            // pressed.
            sleep(1);
        }


        robot.readyHardware();
        blackboard.put(ALLIANCE_KEY, "RED");

        waitForStart();

        auto.speed = 0.5;

        //The code to run once play has been pressed goes here.
        robot.launcher.switchToFrontLaunch();
        robot.intake.flowerBarUp();
        auto.moveAndStall(FORWARD, 20, 0);
        sleep(8500);
        robot.turretServo.setPosition(0);
        launching = true;
        robot.launcher.switchStateSwitcherNoTurret();
        waitWhileLaunching();
        robot.launcher.stopLaunch();
        robot.intake.flowerBarDown();
        auto.moveAndStall(FORWARD, 250, 0);
        auto.moveAndStall(RIGHT, 370, 0);
        auto.moveAndStall(TURN_RIGHT, 1340, 0);
        robot.intake.runIntake();
        auto.moveAndStall(FORWARD, 335, 0);
        sleep(1750);
        auto.moveAndStall(BACKWARD, 245, 0);
        auto.moveAndStall(FORWARD, 75, 0);
        auto.moveAndStall(BACKWARD, 50, 0);
        auto.moveAndStall(FORWARD, 50, 0);
        auto.moveAndStall(TURN_RIGHT, 1270, 0);
        robot.launcher.switchToAutoSideLaunch();
        robot.intake.stopIntake();
        launching = true;
        robot.launcher.switchStateSwitcherNoTurret();
        waitWhileLaunching();
        robot.launcher.stopLaunch();
        robot.intake.flowerBarUp();
        auto.moveAndStall(TURN_RIGHT, 100, 0);
        auto.moveAndStall(RIGHT, 1100, 0);
        auto.moveAndStall(FORWARD, 120, 0);
    }

    private void waitWhileLaunching() {
        launchStartTime = getRuntime();
        while (launching) {
            robot.launcher.update();
            if (getRuntime() - launchStartTime >= 3) {
                launching = false;
            }
            sleep(1);
        }
    }
}