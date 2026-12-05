package org.firstinspires.ftc.teamcode.subsystems.turret;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.common.Subsystem;
import org.firstinspires.ftc.teamcode.subsystems.drive.MecanumDrive;

public class Turret extends Subsystem {
    private final MecanumDrive drive;
    private final CRServo pollenTurret;
    private double manualPower;
    private int zeroTicks;

    public Turret(HardwareMap hardwareMap, MecanumDrive drive) {
        this.drive = drive;
        pollenTurret = hardwareMap.get(CRServo.class, HardwareNames.pollenturret);
        pollenTurret.setDirection(DcMotorSimple.Direction.FORWARD);
        stop();
        zeroEncoder();
    }

    public void setDriverInput(boolean right, boolean left) {
        // Releasing the D-pad or pressing both directions commands neutral.
        manualPower = ((right ? 1 : 0) - (left ? 1 : 0)) * TurretConstants.MANUAL_POWER;
    }

    @Override
    public void periodic() {
        pollenTurret.setPower(manualPower);
    }

    public void stop() {
        manualPower = 0;
        pollenTurret.setPower(0);
    }

    public void zeroEncoder() {
        // Capture a software offset without changing the drive motor's run mode.
        zeroTicks = drive.getBackRightEncoderTicks();
    }

    @Override
    public void writeTelemetry(Telemetry telemetry) {
        int ticks = drive.getBackRightEncoderTicks();
        int relativeTicks = ticks - zeroTicks;
        double angleDegrees = relativeTicks * 360.0 * TurretConstants.ENCODER_DIRECTION
                / (TurretConstants.ENCODER_TICKS_PER_REVOLUTION
                * TurretConstants.ENCODER_REVS_PER_TURRET_REV);
        telemetry.addData("Turret power", "%.2f", manualPower);
        telemetry.addData("Turret encoder (raw / relative ticks)", "%d / %d", ticks, relativeTicks);
        telemetry.addData("Turret angle from zero (deg)", "%.1f", angleDegrees);
    }
}
