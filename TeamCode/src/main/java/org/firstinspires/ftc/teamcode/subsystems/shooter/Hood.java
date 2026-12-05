package org.firstinspires.ftc.teamcode.subsystems.shooter;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;

public class Hood extends Subsystem {
    private Servo pollen_hood = null;
    //private Servo nectar_hood = null;
    private boolean Right;
    private boolean Left;
    double hoodpos;

    public Hood(HardwareMap hardwareMap){

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        pollen_hood = hardwareMap.get(Servo.class, HardwareNames.pollen_hood); //TODO: Replace this with control station connection
        //nectar_hood = hardwareMap.get(Servo.class, HardwareNames.nectar_hood); //TODO: Replace this with control station connection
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
        pollen_hood.setDirection(Servo.Direction.FORWARD); //TODO: Test intake direction.
        //nectar_hood.setDirection(Servo.Direction.FORWARD); //TODO: Test intake direction.
    }
    @Override
    public void periodic() {

        if (Right) {
            hoodpos += .1;
        }
        else if (Left) {
            hoodpos -= .1;
        }
        else {
            hoodpos = pollen_hood.getPosition();
        }
        //Sets flywheel motor power. TODO: Test if power is good, it can be increased or decreased.
        pollen_hood.setPosition(hoodpos);
    }
    public void setDriverInput(boolean right, boolean left) {
        Right = right;
        Left = left;
    }


    @Override
    public void writeTelemetry(Telemetry telemetry) {
        //telemetry.addData("Transfer", "%4.2f", pollen_hood.getPosition());
    }
}
