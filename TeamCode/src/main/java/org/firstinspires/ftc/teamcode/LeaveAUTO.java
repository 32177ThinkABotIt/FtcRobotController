package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Main Auto")
public class LeaveAUTO extends LinearOpMode {
    @Override
    public void runOpMode() {
        // Create robot object
        RobotThink robot = new RobotThink(hardwareMap);
        waitForStart();

        while (opModeIsActive()) {
            // Drive forward for 3 seconds for LEAVE points
            robot.drivetrain.drive(1,0,0);
            sleep(3000);
            robot.drivetrain.drive(0,0,0);
        }
    }
}
