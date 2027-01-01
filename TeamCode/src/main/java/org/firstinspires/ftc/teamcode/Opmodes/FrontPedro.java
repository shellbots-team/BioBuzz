package org.firstinspires.ftc.teamcode.Opmodes;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.Robot;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;


@Autonomous(group = "Test", name = "Front Pedro")
public class FrontPedro extends LinearOpMode {
    private Robot robot;
    private AutonomousPLUS auto;

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55.13, 8.6865, 90);
    private final Pose moveToLaunch = poseFactory.of(55.13, 12.63, 90);
    private final Pose moveToFlowerStart = poseFactory.of(55.13, 12.63, 90);
    private final Pose moveToFlower = poseFactory.of(31.0625, 46.75, 180);
    private final Pose moveToFlowerControl1 = poseFactory.of(55, 28, 0);
    private final Pose moveToFlowerControl2 = poseFactory.of(34.75, 34.75, 0);
    private final Pose moveIntoFlower = poseFactory.of(13.06, 46.75, 180);
    private final Pose moveOutOfFlower = poseFactory.of(31.06, 46.75, 180);
    private final Pose moveToLaunchTwoStart = poseFactory.of(31.06, 46.75, 180);
    private final Pose moveToLaunchTwo = poseFactory.of(59, 131.37, 270);
    private final Pose moveToLaunchTwoControl1 = poseFactory.of(7.6295, 68.103, 0);
    private final Pose moveToLaunchTwoControl2 = poseFactory.of(0, 122.8472, 0);
    private final Pose moveToLaunchTwoControl3 = poseFactory.of(69.7445, 109.4441, 0);
    private final Pose moveToFlowerTwoStart = poseFactory.of(59, 131.37, 270);
    private final Pose moveToFlowerTwo = poseFactory.of(46.75, 112.94, 90);
    private final Pose moveIntoFlowerTwo = poseFactory.of(46.75, 128.94, 90);
    private final Pose moveToLaunchThreeStart = poseFactory.of(46.75, 128.94, 90);
    private final Pose moveToLaunchThree = poseFactory.of(59, 131.37, 270);
    private final Pose moveToLaunchThreeControl1 = poseFactory.of(53.782, 94.8622, 0);
    private final Pose moveToParkStart = poseFactory.of(59, 131.37, 2790);
    private final Pose moveToPark = poseFactory.of(15.6739, 89.0157, 0);

    public Command autoRoutine() {
        return sequential(
                robot.ivyCommands.flowerBarUp(),
                follow(follower, moveToLaunch()),
                robot.ivyCommands.launch(),
                follow(follower, moveToFlower()),
                parallel(robot.ivyCommands.flowerBarDown(), robot.ivyCommands.intake()),
                follow(follower, moveIntoFlower()),
                waitMs(2000),
                follow(follower, moveOutOfFlower()),
                follow(follower, moveToLaunchTwo()),
                parallel(robot.ivyCommands.flowerBarUp(), robot.ivyCommands.stopIntake()),
                robot.ivyCommands.launch(),
                follow(follower, moveToFlowerTwo()),
                parallel(robot.ivyCommands.flowerBarDown(), robot.ivyCommands.intake()),
                follow(follower, moveIntoFlowerTwo()),
                waitMs(2000),
                follow(follower, moveToLaunchThree()),
                parallel(robot.ivyCommands.flowerBarUp(), robot.ivyCommands.stopIntake()),
                robot.ivyCommands.launch(),
                follow(follower, moveToPark())
        );
    }

    public void runOpMode() {
        robot = new Robot(hardwareMap, telemetry, this);
        auto = new AutonomousPLUS(robot);

        robot.readyHardware();

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();


        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            robot.update();
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }
    public Path moveToLaunch() {
        return Paths.line(start, moveToLaunch).linear(start, moveToLaunch);
    }

    public Path moveToFlower() {
        return Paths.curve(moveToFlowerStart, moveToFlowerControl1, moveToFlowerControl2, moveToFlower).linear(moveToFlowerStart, moveToFlower);
    }

    public Path moveIntoFlower() {
        return Paths.line(moveToFlower, moveIntoFlower).tangent();
    }

    public Path moveOutOfFlower() {
        return Paths.line(moveIntoFlower, moveOutOfFlower).reverseTangent();
    }

    public Path moveToLaunchTwo() {
        return Paths.curve(moveToLaunchTwoStart, moveToLaunchTwoControl1, moveToLaunchTwoControl2, moveToLaunchTwoControl3, moveToLaunchTwo).linear(moveToLaunchTwoStart, moveToLaunchTwo);
    }

    public Path moveToFlowerTwo() {
        return Paths.line(moveToFlowerTwoStart, moveToFlowerTwo).linear(moveToFlowerTwoStart, moveToFlowerTwo);
    }

    public Path moveIntoFlowerTwo() {
        return Paths.line(moveToFlowerTwo, moveIntoFlowerTwo).tangent();
    }

    public Path moveToLaunchThree() {
        return Paths.curve(moveToLaunchThreeStart, moveToLaunchThreeControl1, moveToLaunchThree).linear(moveToLaunchThreeStart, moveToLaunchThree);
    }

    public Path moveToPark() {
        return Paths.line(moveToParkStart, moveToPark).linear(moveToParkStart, moveToPark);
    }
}

