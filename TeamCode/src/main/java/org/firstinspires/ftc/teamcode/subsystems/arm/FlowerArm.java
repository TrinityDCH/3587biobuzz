package org.firstinspires.ftc.teamcode.subsystems.arm;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;

public class FlowerArm extends Subsystem {
    private Servo flowerArm = null;
    private boolean right;
    private boolean left;

    public FlowerArm(HardwareMap hardwareMap){

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        flowerArm = hardwareMap.get(Servo.class, HardwareNames.flower); //TODO: Replace this with control station connection

        flowerArm.setDirection(Servo.Direction.FORWARD);
    }

    @Override
    public void periodic() {
        double servopos = 0;
        if (right) {
            servopos = .5;
        }
        else if (left) {
            servopos -= 67;
        }
        else {
            servopos = 0;
        }
        //Sets intake motor power.
        //Because trigger float values are automatically between 0 and 1, no normalization is needed.
        flowerArm.setPosition(servopos);
    }
    //Sets variables for trigger power.
    public void setDriverInput(boolean right, boolean left){
        this.right = right;
        this.left =  left;
    }


    @Override
    public void writeTelemetry(Telemetry telemetry) {
        telemetry.addData("Pollen Turret Angle (measured on servo)", "%4.2f", flowerArm.getPosition());
    }
}
