package org.firstinspires.ftc.teamcode.subsystems.transfer;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;

public class Transfer extends Subsystem {

    private DcMotor transfer = null;
    private boolean Right;
    private boolean Left;
    double transferPower;

    public Transfer(HardwareMap hardwareMap){

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        transfer = hardwareMap.get(DcMotor.class, HardwareNames.transfer); //TODO: Replace this with control station connection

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
        transfer.setDirection(DcMotor.Direction.FORWARD); //TODO: Test intake direction.
    }

    @Override
    public void periodic() {

        if (Right) {
            transferPower = .75;
        }
        else if (Left) {
            transferPower = -.75;
        }
        else {
            transferPower = 0;
        }
        //Sets intake motor power. TODO: Test if .5 is good, it can be increased or decreased.
        transfer.setPower(transferPower);
    }
    //Sets variables for trigger power.
    public void setDriverInput(boolean right, boolean left){
        this.Right = right;
        this.Left =  left;
    }


    @Override
    public void writeTelemetry(Telemetry telemetry) {
        telemetry.addData("Transfer", "%4.2f", transferPower);
    }
}
