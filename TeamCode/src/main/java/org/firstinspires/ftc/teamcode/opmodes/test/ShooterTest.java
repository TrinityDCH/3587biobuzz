package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.common.Robot;
@TeleOp(name="ShooterTest", group="Linear OpMode")
public class ShooterTest extends LinearOpMode {
    public Robot robot;
    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap);

        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        runtime.reset();

        while (opModeIsActive()){

            if (gamepad1.aWasPressed()) {
                robot.shooter.toggleShooter();
            }
            if (gamepad1.xWasPressed()) {
                robot.shooter.toggleGate();
            } //If the shooter code works, add this to the main.


            telemetry.addData("Status", "Run Time: " + runtime.toString());

            robot.shooter.periodic();
            //robot.hood.periodic();
            robot.shooter.writeTelemetry(telemetry);
            //robot.hood.writeTelemetry(telemetry);
            telemetry.update();
        }

    }
}