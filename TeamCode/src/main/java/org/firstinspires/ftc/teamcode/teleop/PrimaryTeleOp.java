package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Primary TeleOp")
public class PrimaryTeleOp extends OpMode {
    DcMotor frontLeft, frontRight, backLeft, backRight, launcher, intake;
    CRServo servoRight, servoLeft, servoPosition;
    double forward = 0;
    double strafe = 0;
    double rotate = 0;
    double launchPower = 0;
    double intakePower = 0;
    double servoIntake = 0;
    double spin = 0;



    @Override
    public void init() {
        telemetry.addLine("Initializing");

        frontLeft = hardwareMap.get(DcMotor.class, "frontleft");
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight = hardwareMap.get(DcMotor.class, "frontright");
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft = hardwareMap.get(DcMotor.class, "backleft");
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight = hardwareMap.get(DcMotor.class, "backright");
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher = hardwareMap.get(DcMotor.class, "launch");
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake = hardwareMap.get(DcMotor.class, "intake");
        servoRight = hardwareMap.get(CRServo.class, "servoright");
        servoLeft = hardwareMap.get(CRServo.class, "servoleft");
        servoPosition = hardwareMap.get(CRServo.class, "servoposition");

        servoRight.setDirection(CRServo.Direction.REVERSE);
        servoPosition.setDirection(CRServo.Direction.REVERSE);


        telemetry.addLine("Initialized");

    }

    @Override
    public void loop() {
        telemetry.addLine("Launch Speed:" + launchPower);

        forward = -gamepad1.left_stick_x;
        strafe = gamepad1.left_stick_y;
        rotate = gamepad1.right_trigger - gamepad1.left_trigger;

        if(gamepad1.aWasPressed()) {
            if(spin == 0) {
                spin += 1;
            } else {
                spin -= 1;
            }
        }

        if(gamepad1.xWasPressed()) {
            if(servoIntake == 0) {
                servoIntake += 1;
                intakePower += 1;
            } else {
                servoIntake -= 1;
                intakePower -= 1;
            }
        }

        if(servoIntake == 1) {
            telemetry.addLine("Intake is on");
        } else {
            telemetry.addLine("Intake is off");
        }

        if(gamepad1.dpadUpWasPressed()) {
            launchPower += .05;
        }

        if(gamepad1.dpadDownWasPressed()) {
          launchPower -= .05;
        }


        frontLeft.setPower(forward + strafe + rotate);
        backLeft.setPower(forward - strafe - rotate);
        frontRight.setPower(forward - strafe + rotate);
        backRight.setPower(forward + strafe - rotate);

        launcher.setPower(launchPower);
        intake.setPower(intakePower);
        servoLeft.setPower(servoIntake);
        servoRight.setPower(servoIntake);
        servoPosition.setPower(spin);

    }
}
