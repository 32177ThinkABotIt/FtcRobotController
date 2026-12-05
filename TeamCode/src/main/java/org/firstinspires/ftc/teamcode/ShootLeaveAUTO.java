package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Main Auto")
public class ShootLeaveAUTO extends LinearOpMode {
    @Override
    public void runOpMode() {
        // Create robot object
        RobotThink robot = new RobotThink(hardwareMap);
        waitForStart();

        while (opModeIsActive()) {
            // Shoot by enabling everything
            robot.outtake.autopower(1);
            robot.intake.autopower(0.4);
            robot.transfer.autopower(0.5);
            // Keep everything on for 5 seconds
            sleep(5000);
            robot.disableAll();

            // Drive forward for 3 seconds for LEAVE points
            robot.drivetrain.drive(1,0,0);
            sleep(3000);
            robot.drivetrain.drive(0,0,0);
        }
    }
}
