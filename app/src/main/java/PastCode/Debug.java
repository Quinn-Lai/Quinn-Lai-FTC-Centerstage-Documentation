package PastCode;

//package org.firstinspires.ftc.Automonous;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.Blinker;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;

import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.qualcomm.robotcore.util.Range;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Disabled
@TeleOp()
public class Debug extends LinearOpMode
{
    //Parts

    private DcMotor LFmotor = null;
    private DcMotor RFmotor = null;
    private DcMotor LBmotor = null;
    private DcMotor RBmotor = null;

    private Blinker control_Hub;
    private Blinker expansion_Hub;
    private IMU imu;

    @Override public void runOpMode()
    {

        control_Hub = hardwareMap.get(Blinker.class, "Control Hub");
        expansion_Hub = hardwareMap.get(Blinker.class, "Expansion Hub 2");
        imu = hardwareMap.get(IMU.class, "imu");
        LFmotor  = hardwareMap.get(DcMotor.class, "LFmotor");
        RFmotor = hardwareMap.get(DcMotor.class, "RFmotor");
        LBmotor  = hardwareMap.get(DcMotor.class, "LBmotor");
        RBmotor = hardwareMap.get(DcMotor.class, "RBmotor");

        LFmotor.setDirection(DcMotor.Direction.FORWARD);
        LBmotor.setDirection(DcMotor.Direction.FORWARD);
        RFmotor.setDirection(DcMotor.Direction.REVERSE);
        RBmotor.setDirection(DcMotor.Direction.REVERSE);

        LFmotor.setMode(DcMotor.RunMode.RUN_USING_ENCODERS);
        LBmotor.setMode(DcMotor.RunMode.RUN_USING_ENCODERS);
        RFmotor.setMode(DcMotor.RunMode.RUN_USING_ENCODERS);
        RBmotor.setMode(DcMotor.RunMode.RUN_USING_ENCODERS);

        telemetry.addLine("Let the Battle Begin");
        telemetry.update();

        waitForStart();

        LFmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        LBmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        RFmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        RBmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        telemetry.update();

        while (opModeIsActive()) {

            telemetry.addLine("Test starting");
            telemetry.update();

            sleep(1000);

            testLFmotor(50);
            sleep(3000);
            testRFmotor(50);
            sleep(3000);
            testLBmotor(50);
            sleep(3000);
            testRBmotor(50);
            sleep(3000);

            telemetry.addLine("Test Done");
            telemetry.update();

            break;

        }
    }

    private void testLFmotor(int distance){
        double CPR = 537.7;
        double diameter = 9.6;
        double circumference = Math.PI * diameter;

        double numerator = CPR*distance;
        double denominator = circumference;

        double countsTravel = numerator/denominator;
        int countsTravels=((int)countsTravel);

        LFmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        LFmotor.setTargetPosition(countsTravels);

        LFmotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        LFmotor.setPower(0.35);

        while(LFmotor.isBusy()){
            telemetry.addLine("Testing LF motor");
            telemetry.addData("countsTravels:",countsTravels);
            telemetry.addData("LFmotor current pos:", LFmotor.getCurrentPosition());
            telemetry.update();
        }

        LFmotor.setPower(0);
    }

    private void testRFmotor(int distance){
        double CPR = 537.7;
        double diameter = 9.6;
        double circumference = Math.PI * diameter;

        double numerator = CPR*distance;
        double denominator = circumference;

        double countsTravel = numerator/denominator;
        int countsTravels=((int)countsTravel);

        RFmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        RFmotor.setTargetPosition(countsTravels);

        RFmotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        RFmotor.setPower(0.35);

        while(RFmotor.isBusy()){
            telemetry.addLine("Testing RF motor");
            telemetry.addData("countsTravels:",countsTravels);
            telemetry.addData("RFmotor current pos:", RFmotor.getCurrentPosition());
            telemetry.update();
        }

        RFmotor.setPower(0);
    }

    private void testLBmotor(int distance){
        double CPR = 537.7;
        double diameter = 9.6;
        double circumference = Math.PI * diameter;

        double numerator = CPR*distance;
        double denominator = circumference;

        double countsTravel = numerator/denominator;
        int countsTravels=((int)countsTravel);

        LBmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        LBmotor.setTargetPosition(countsTravels);

        LBmotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        LBmotor.setPower(0.35);

        while(LBmotor.isBusy()){
            telemetry.addLine("Testing LBmotor");
            telemetry.addData("countsTravels:",countsTravels);
            telemetry.addData("LBmotor current pos:", LBmotor.getCurrentPosition());
            telemetry.update();
            idle();
        }

        LBmotor.setPower(0);
    }

    private void testRBmotor(int distance){
        double CPR = 537.7;
        double diameter = 9.6;
        double circumference = Math.PI * diameter;

        double numerator = CPR*distance;
        double denominator = circumference;

        double countsTravel = numerator/denominator;
        int countsTravels=((int)countsTravel);

        RBmotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        RBmotor.setTargetPosition(countsTravels);

        RBmotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        RBmotor.setPower(0.35);

        while(RBmotor.isBusy()){
            telemetry.addLine("Testing RBmotor");
            telemetry.addData("countsTravels:",countsTravels);
            telemetry.addData("RBmotor current pos:", RBmotor.getCurrentPosition());
            telemetry.update();
        }

        RBmotor.setPower(0);
    }
}