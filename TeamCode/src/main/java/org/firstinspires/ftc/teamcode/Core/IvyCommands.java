package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

public class IvyCommands {
    private Robot robot;

    public IvyCommands(Robot robot) {
        this.robot = robot;
    }

    public Command launch() {
        return Command.build()
            .setStart(() -> {
                robot.launcher.switchStateSwitcherNoTurret();
            })
            .setDone(() -> robot.launcher.haveWeLaunched())
            .requiring(robot.launcher);
    }


    public Command flowerBarUp() {
        return Command.build()
            .setStart(() -> {
                robot.intake.flowerBarUp();
            })
            .setDone(() -> {
                if (robot.intake.barUp()) {
                    return true;
                } else {
                    return false;
                }
            })
            .requiring(robot.intake);
    }

    public Command flowerBarDown() {
        return Command.build()
            .setStart(() -> {
                robot.intake.flowerBarDown();
            })
            .setDone(() -> true)
            .requiring(robot.intake);
    }

    public Command intake() {
        return Command.build()
            .setStart(() -> {
                robot.intake.runIntake();
            })
            .setDone(() -> true)
            .requiring(robot.intake);
    }
    public Command stopIntake() {
        return Command.build()
            .setStart(() -> {
                robot.intake.stopIntake();
            })
            .setDone(() -> true)
            .requiring(robot.intake);
    }
}



