package org.firstinspires.ftc.teamcode.Opmodes;

import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.FORWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.RIGHT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_RIGHT;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.Robot;

@Disabled // TODO remove this if you ever want to run the program
@Autonomous(group = "Templates", name = "Legacy Linear Autonomous")
public class SideAuto extends LinearOpMode {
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

        waitForStart();

        auto.moveAndStall(RIGHT, 1000, 0);
        auto.moveAndStall(TURN_RIGHT, 150, 0);
        launching = true;
        robot.launcher.switchStateSwitcher();
        waitWhileLaunching();
        robot.launcher.stopLaunch();
        auto.moveAndStall(TURN_LEFT, 150, 0);
        auto.moveAndStall(FORWARD, 3000, 0);
    }


    private void waitWhileLaunching() {
        launchStartTime = getRuntime();
        while (launching) {
            robot.launcher.update();
            if (getRuntime() - launchStartTime >= 10) {
                launching = false;
            }
        }
    }
}

