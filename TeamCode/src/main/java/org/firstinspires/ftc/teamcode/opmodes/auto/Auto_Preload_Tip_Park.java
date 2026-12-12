package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.pedropathing.api.Paths;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.common.HardwareNames;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;


@Autonomous
public class Auto_Preload_Tip_Park extends OpMode {
    private Follower follower;
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor transfer = null;
    private DcMotor intake = null;
    private DcMotorEx pollen_flywheel = null;
    private Servo pollengate = null;
   // private Servo flower = null;
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(58.75, 9, 90);
    private final Pose shoot = p.of(56, 18, 90);
    private final Pose preparePickup = p.of(11, 14, 250);
    private final Pose enactPickup = p.of(7.2, 11.6, 270);
    private final Pose cPoint1 = p.of(32, 40, 180);
    private final Pose cPoint2 = p.of(11, 100, 180);
    private final Pose shoot2 = p.of(56, 120 , 270);
   // private final Pose flowerGrab = p.of(47,130,90);
    private final Pose park = p.of(13, 118, 0);



    private Path shootInit() {
        return line(startPose, shoot).linear(startPose, shoot);
    }
    private Path pickUpOne() {
        return line(shoot, preparePickup).linear(shoot,preparePickup);
    }
    private Path pickUpTwo() {
        return line(preparePickup, enactPickup).linear(preparePickup, enactPickup)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.3));
    }
    private Path shootOne() {
        return Paths.curve(enactPickup, cPoint1, cPoint2, shoot2).linear(enactPickup, shoot2);
    }
    /*
    private Path flowerPickup() {
        return line(shoot2, flowerGrab).linear(shoot2, flowerGrab);
    }
    private Path shootTwo() {
        return line(flowerGrab, shoot2).linear(flowerGrab, shoot2);
    }
    */
    private Path park() {
        return line(shoot2, park).linear(shoot2, park);
    }
    private Command autoRoutine() {
        return sequential(
                follow(follower, shootInit()).with(shootPollenPrep),
                shootPollen,
                waitT(2200),
                waitT(500),
                stopShoot,
                follow(follower, pickUpOne()),
                intakePollen(1),
                follow(follower, pickUpTwo()),
                intakePollen(0.8),
                follow(follower, shootOne()).with(shootPollenPrep),
                shootPollen,
                waitT(2200),
                waitT(500),
                stopShoot,
                /*follow(follower, flowerPickup()),
                flowerMove(.66),
                intakePollen(1),
                waitT(750),
                flowerMove(0),
                follow(follower, shootTwo()).with(shootPollenPrep),
                shootPollen,
                waitT(2500),
                waitT(500),
                stopShoot, */
                follow(follower, park())
        );
    }

    private final Command shootPollenPrep = Command.build()
            .setStart(() -> {
                pollen_flywheel.setVelocity(1670);
                pollengate.setPosition(0.33);
            })
            .setDone(() ->  pollen_flywheel.getVelocity()>1640);
    private final Command shootPollen = Command.build()
            .setStart(() -> {
                intake.setPower(1);
                transfer.setPower(1);
                pollengate.setPosition(0);
            })
            .setDone(() -> true);
    private final Command stopShoot = Command.build()
            .setStart(() -> {
                intake.setPower(0);
                transfer.setPower(0);
                pollen_flywheel.setVelocity(0);
            })
            .setDone(() -> true);
     private final Command waitT(long t) {
        return Command.build()
                .setStart(()->runtime.reset())
                .setDone(() -> runtime.seconds()>2.5)
                .setEnd(endCondition -> pollengate.setPosition(.33));
    }

    private final Command intakePollen(double t) {
        return Command.build()
                .setStart(() -> {
                    intake.setPower(t);
                    transfer.setPower(t);
                    pollengate.setPosition(0.33);
                })
                .setDone(() -> true);
    }
    /*
    private final Command flowerMove(double t) {
         return Command.build()
                 .setStart(() -> flower.setPosition(t))
                 .setDone(() -> true);
    }
    */

    @Override
    public void init() {
        transfer = hardwareMap.get(DcMotor.class, HardwareNames.transfer);
        pollen_flywheel = hardwareMap.get(DcMotorEx.class, HardwareNames.pollen_flywheel);
        intake = hardwareMap.get(DcMotor.class, HardwareNames.intake);
        pollengate = hardwareMap.get(Servo.class, HardwareNames.pollengate);
        //flower = hardwareMap.get(Servo.class, "flower");
        pollengate.setPosition(0);
       // flower.setPosition(0);
        transfer.setDirection(DcMotor.Direction.FORWARD);
        pollen_flywheel.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotor.Direction.REVERSE);
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }
    @Override
    public void start() {
        schedule(autoRoutine());
    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        telemetry.addData("Status", "Run Time: " + runtime.toString());
        telemetry.update();
    }
}