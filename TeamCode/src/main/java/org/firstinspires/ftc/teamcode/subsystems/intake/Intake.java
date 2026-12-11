package org.firstinspires.ftc.teamcode.subsystems.intake;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;
import org.firstinspires.ftc.teamcode.subsystems.drive.Pinpoint;

public class Intake extends Subsystem {

    private DcMotor intake = null;
    private float right;
    private float left;
    double intakePower;

    public Intake(HardwareMap hardwareMap){

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        intake = hardwareMap.get(DcMotor.class, HardwareNames.intake); //TODO: Replace this with control station connection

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
        intake.setDirection(DcMotor.Direction.REVERSE);
    }

    @Override
    public void periodic() {

        if (right != 0) {
            intakePower = right*.9;
        }
        else if (left != 0) {
            intakePower = -left*.9;
        }
        else {
            intakePower = 0;
        }
        //Sets intake motor power.
        //Because trigger float values are automatically between 0 and 1, no normalization is needed.
        intake.setPower(intakePower);
    }
    //Sets variables for trigger power.
    public void setDriverInput(float right, float left){
        this.right = right;
        this.left =  left;
    }


    @Override
    public void writeTelemetry(Telemetry telemetry) {
        telemetry.addData("Intake", "%4.2f", intakePower);
    }
}
