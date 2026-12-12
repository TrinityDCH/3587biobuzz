package org.firstinspires.ftc.teamcode.subsystems.shooter;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;

public class Shooter extends Subsystem {

    private DcMotorEx pollen_flywheel = null;
    //private DcMotorEx nectar_flywheel = null;
    private Servo pollen_gate = null;
    private Servo nectar_gate = null;
    double pollenGoalSpeed;
    //double nectarGoalSpeed;
    double currentPollenVelocity;
    //double currentNectarVelocity;
    boolean pollenblock = false;
    public static boolean pollenReady;
    //boolean nectarReady;
    private boolean enabled;

    public Shooter(HardwareMap hardwareMap){

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        pollen_flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.pollen_flywheel); //TODO: Replace this comment with control station connection
        //nectar_flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.nectar_flywheel); //TODO: Replace this with comment control station connection
        pollen_gate = hardwareMap.get(Servo.class, HardwareNames.pollengate);
        //nectar_gate = hardwareMap.get(Servo.class, HardwareNames.nectar_gate);
        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        pollen_flywheel.setDirection(DcMotor.Direction.REVERSE); //TODO: Test direction.
        //nectar_flywheel.setDirection(DcMotor.Direction.FORWARD); //TODO: Test direction.
        pollen_flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        pollen_flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //nectar_flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        //nectar_flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    @Override
    public void periodic() {

        if (enabled) {
            pollenGoalSpeed = ShooterConstants.pollenSpeed;
            //nectarGoalSpeed = ShooterConstants.nectarSpeed;
        } else {
            pollenGoalSpeed = 0;
            //nectarGoalSpeed = 0;
        }
        //Sets flywheel motor power. TODO: Test if power is good, it can be increased or decreased.
        pollen_flywheel.setVelocity(pollenGoalSpeed);
        //nectar_flywheel.setVelocity(nectarGoalSpeed);

        //Measures current speed.
        currentPollenVelocity = pollen_flywheel.getVelocity();
        //currentNectarVelocity = nectar_flywheel.getVelocity();

        //Tests if the speed is within 10% of goal speed for accuracy.
        if (enabled) {
            if (currentPollenVelocity / pollenGoalSpeed >= .95) {
                pollenReady = true;
            } else {
                pollenReady = false;
            }

            //if (currentNectarVelocity / nectarGoalSpeed >= .9) {
                //nectarReady = true;
            //} else {
                //nectarReady = false;
            //}
        }
        //Gate now opens if prompted to open, shooter must be enabled and at the right speed.
        //TODO: test if these angles work
        if (enabled) {
            if (pollenblock) {
                if (pollenReady) {
                    pollen_gate.setPosition(.35);
                }
                else {
                    pollen_gate.setPosition(0);
                }
            } else {
                pollen_gate.setPosition(0);
            }
        }
        else {
            pollen_gate.setPosition(.35);
        }

        //if (nectarReady) {
            //nectar_gate.setPosition(0);
        //}
        //else {
            //nectar_gate.setPosition(.3);
        //}
    }
    //Toggles shooter motors
    public void toggleShooter() {
        enabled = !enabled;
    }
    public void toggleGate(){
        pollenblock = !pollenblock;
    }

    @Override
    public void writeTelemetry(Telemetry telemetry) {
        telemetry.addData("Target Velocity (ticks/s)", pollenGoalSpeed);
        telemetry.addData("Actual Velocity (ticks/s)", currentPollenVelocity);
        //telemetry.addData("Target Velocity (ticks/s)", nectarGoalSpeed);
        //telemetry.addData("Actual Velocity (ticks/s)", currentNectarVelocity);
        telemetry.addData("Pollen Motor Ready:", pollenblock);
        //telemetry.addData("Nectar Motor Ready:", nectarReady);
    }
}
