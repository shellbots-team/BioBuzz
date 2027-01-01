package org.firstinspires.ftc.teamcode.Opmodes;

import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.BACKWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.FORWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_RIGHT;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.Robot;


@Autonomous(group = "Core", name = "Front Flower")
public class FrontFlowerAuto extends LinearOpMode {
    private Robot robot;
    private AutonomousPLUS auto;

    public static final String ALLIANCE_KEY = "Alliance";
    public static final String PATTERN_KEY = "Pattern";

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

        auto.speed = 0.5;

        waitForStart();

        //The code to run once play has been pressed goes here.

        robot.intake.flowerBarUp();
        auto.moveAndStall(FORWARD, 100, 0);
        launching = true;
        robot.launcher.switchStateSwitcherNoTurret();
        waitWhileLaunching();
        robot.launcher.stopLaunch();
        auto.moveAndStall(LEFT, 1000, 0);
        auto.moveAndStall(FORWARD, 1165, 0);
        robot.intake.flowerBarDown();
        auto.moveAndStall(TURN_LEFT, 680, 0);
        robot.intake.runIntake();
        auto.moveAndStall(FORWARD, 420, 0);
        sleep(2000);
        auto.moveAndStall(BACKWARD, 220, 0);
        auto.moveAndStall(FORWARD, 50, 0);
        auto.moveAndStall(BACKWARD, 50, 0);
        auto.moveAndStall(FORWARD, 50, 0);
        auto.moveAndStall(TURN_RIGHT, 1380, 0);
        robot.intake.stopIntake();
        robot.intake.flowerBarUp();
        auto.moveAndStall(LEFT, 1300, 0);
        auto.moveAndStall(BACKWARD, 20, 0);
    }
    private void waitWhileLaunching() {
        launchStartTime = getRuntime();
        while (launching) {
            robot.launcher.update();
            if (getRuntime() - launchStartTime >= 3.5) {
                launching = false;
            }
            sleep(1);
        }
    }
}

