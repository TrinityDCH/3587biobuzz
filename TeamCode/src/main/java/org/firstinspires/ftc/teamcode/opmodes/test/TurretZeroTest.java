package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.common.Robot;

@TeleOp(name="TurretZeroTest", group="Linear OpMode")
public class TurretZeroTest extends LinearOpMode {
    public Robot robot;
    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap);

        try {
            telemetry.addLine("D-pad left/right moves turret. Release to stop. A zeros at rest.");
            telemetry.update();
            waitForStart();
            runtime.reset();

            while (opModeIsActive()) {
                boolean right = gamepad1.dpad_right;
                boolean left = gamepad1.dpad_left;
                robot.turret.setDriverInput(right, left);
                robot.turret.periodic();
                if (gamepad1.aWasPressed() && !right && !left) {
                    robot.turret.zeroEncoder();
                }

                telemetry.addData("Run time", runtime.toString());
                robot.turret.writeTelemetry(telemetry);
                telemetry.update();
            }
        } finally {
            robot.stop();
        }
    }
}
