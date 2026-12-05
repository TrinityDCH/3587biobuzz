package org.firstinspires.ftc.teamcode.common;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.arm.FlowerArm;
import org.firstinspires.ftc.teamcode.subsystems.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.drive.Pinpoint;
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake;
import org.firstinspires.ftc.teamcode.subsystems.shooter.Hood;
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.transfer.Transfer;
import org.firstinspires.ftc.teamcode.subsystems.vision.TurretCamera;
import org.firstinspires.ftc.teamcode.subsystems.turret.Turret;

import java.util.Arrays;
import java.util.List;

public class Robot {

    public final Pinpoint pinpoint;
    public final MecanumDrive drive;
    public final TurretCamera turretcam;
    public final Intake intake;
    public final Transfer transfer;
    public final Shooter shooter;
    public final Turret turret;
    //public final Hood hood;
    //public final FlowerArm arm;
    private final List<Subsystem> subsystems;

    public Robot(HardwareMap hardwareMap){
        pinpoint = new Pinpoint(hardwareMap);
        drive =  new MecanumDrive(hardwareMap, pinpoint);
        turretcam = new TurretCamera(hardwareMap);
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap, drive);
        //hood = new Hood(hardwareMap);
        //arm = new FlowerArm(hardwareMap);

        //REMINDER: add subsystems to this list when they're created.
        subsystems = Arrays.asList(drive, pinpoint, intake, transfer, shooter, turret); //Arm, turretcam, and hood aren't added yet.
    }

    public void periodic(){
        pinpoint.periodic();
        drive.periodic();
        //turretcam.periodic();
        intake.periodic();
        transfer.periodic();
        shooter.periodic();
        turret.periodic();
        //hood.periodic();
        //arm.periodic();
    }

    public void writeTelemetry(Telemetry telemetry){
        for (Subsystem a : subsystems){
            a.writeTelemetry(telemetry);
        }
    }
    public void stop(){
        turret.stop();
        turretcam.shutdown();
    }
}
