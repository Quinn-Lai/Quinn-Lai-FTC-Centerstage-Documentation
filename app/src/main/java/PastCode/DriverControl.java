package PastCode;
 package org.firstinspires.ftc.Testing;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.Blinker;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

@TeleOp

public class DriverControl extends LinearOpMode {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor LFmotor;
    private DcMotor RFmotor;
    private DcMotor LBmotor;
    private DcMotor RBmotor;
    private Blinker expansion_Hub;
    private Blinker control_Hub;
    private DcMotor ArmExtend;
    private DcMotor ArmLift;
    private Servo test;

    @Override
    public void runOpMode()
    {
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        control_Hub = hardwareMap.get(Blinker.class, "Control Hub");
        expansion_Hub = hardwareMap.get(Blinker.class, "Expansion Hub 2");
        LFmotor  = hardwareMap.get(DcMotor.class, "LFmotor");
        RFmotor = hardwareMap.get(DcMotor.class, "RFmotor");
        LBmotor = hardwareMap.get(DcMotor.class, "LBmotor");
        RBmotor = hardwareMap.get(DcMotor.class, "RBmotor");
        ArmLift = hardwareMap.get(DcMotor.class, "ArmLift");
        ArmExtend = hardwareMap.get(DcMotor.class, "ArmExtend");
        test = hardwareMap.get(Servo.class, "Test");

        ArmLift.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        ArmExtend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        ArmExtend.setDirection(DcMotor.Direction.REVERSE);
        RFmotor.setDirection(DcMotor.Direction.REVERSE);
        RBmotor.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();
        runtime.reset();

        while (opModeIsActive())
        {

            double leftPower;
            double rightPower;

            double drive = -gamepad2.left_stick_y;
            double turn  = -gamepad2.right_stick_x;
            leftPower    = Range.clip(drive + turn, -1.0, 1.0);
            rightPower   = Range.clip(drive - turn, -1.0, 1.0);


            if (gamepad2.dpad_left)
            {
                LFmotor.setPower(0.7);
                LBmotor.setPower(-0.7);
                RFmotor.setPower(-0.7);
                RBmotor.setPower(0.7);
            }
            else if (gamepad2.dpad_right)
            {
                LFmotor.setPower(-0.7);
                LBmotor.setPower(0.7);
                RFmotor.setPower(0.7);
                RBmotor.setPower(-0.7);
            }
            else if (gamepad2.dpad_up)
            {
                LFmotor.setPower(0.7);
                LBmotor.setPower(0.7);
                RFmotor.setPower(0.7);
                RBmotor.setPower(0.7);
            }
            else if (gamepad2.dpad_down)
            {
                LFmotor.setPower(-0.7);
                LBmotor.setPower(-0.7);
                RFmotor.setPower(-0.7);
                RBmotor.setPower(-0.7);
            }
            else if (gamepad2.a)
            {
                ArmExtend.setPower(0.5);
            }
            else if (gamepad2.b)
            {
                ArmExtend.setPower(-0.5);
            }

            else if (gamepad2.a == false||gamepad2.b)
            {
                ArmExtend.setPower(0);
            }

            else if (gamepad2.dpad_right == false && gamepad2.dpad_left == false&&gamepad2.dpad_up == false && gamepad2.dpad_down == false)
            {
                if (leftPower != 0 || rightPower != 0)
                {
                    LFmotor.setPower(leftPower/1.2);
                    LBmotor.setPower(leftPower/1.2);
                    RFmotor.setPower(rightPower/1.2);
                    RBmotor.setPower(rightPower/1.2);
                }

                else{
                    LFmotor.setPower(0);
                    LBmotor.setPower(0);
                    RFmotor.setPower(0);
                    RBmotor.setPower(0);
                }
            }

            //Probably some issue with turn in conjunction with drive


            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Motors", "left (%.2f), right (%.2f)", leftPower, rightPower);
            telemetry.addData("Drive:", drive);
            telemetry.addData("Turn:", turn);
            telemetry.addData("Gamepad Val Left:", gamepad2.dpad_left);
            telemetry.addData("Gamepad Val Right:", gamepad2.dpad_right);
            telemetry.addData("Button A:", gamepad2.a);

            telemetry.update();
        }
    }
}

