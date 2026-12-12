package org.firstinspires.ftc.teamcode;




import android.util.Size;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;




// Imports
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.CameraName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;








@Autonomous
public class Automation_Middle extends LinearOpMode {




    private DcMotor lMotor;
    private DcMotor rMotor;



    private VisionPortal vPortal;
    private AprilTagProcessor processor;

    private DcMotor intakeMotor;




    private DcMotor launcher;
    private Servo gate;




    private Servo flipper;




    @Override
    public void runOpMode(){
/*
        processor = new AprilTagProcessor.Builder()
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .build();

        vPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(CameraName.class, "Webcam"))
                .addProcessor(processor)
                .setCameraResolution(new Size(640, 480))
                .setStreamFormat(VisionPortal.StreamFormat.YUY2)
                .enableLiveView(true)
                .setAutoStopLiveView(true)
                .build();

 */
        lMotor = hardwareMap.get(DcMotor.class, "lMotor");
        rMotor = hardwareMap.get(DcMotor.class, "rMotor");
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        launcher = hardwareMap.get(DcMotor.class, "launcherMotor");
        gate = hardwareMap.get(Servo.class, "rSpinner");
        flipper= hardwareMap.get(Servo.class, "flipper");




        telemetry.addData("Status", "Initialized");
        telemetry.update();




        waitForStart();
        double launcherPower=0.63;

        if(opModeIsActive()) {
            gate.setDirection(Servo.Direction.FORWARD);
            gate.setPosition(0.89);

            intakeMotor.setPower(1);
            launcher.setPower(launcherPower);
            // Getting in position to shoot balls
            move(300, "r");
            move(800, "f");
            move(300, "l");

            move(1000, "f");
            move(270, "r");
            // Shoot balls
            gate.setDirection(Servo.Direction.REVERSE);
            gate.setPosition(0.4);
            sleep(4000);
            gate.setDirection(Servo.Direction.FORWARD);
            gate.setPosition(0.89);


            // turn around and move across the map while the intake is on,
            // hopefully we pick up some balls on the way
            move(500, "r");
            move(2000,"f");
            // Shoot balls
            gate.setDirection(Servo.Direction.REVERSE);
            gate.setPosition(0.4);
            sleep(4000);
            gate.setDirection(Servo.Direction.FORWARD);
            gate.setPosition(0.89);


            // moving backward a little to avoid hitting the flower when parking
            move(100,"b");
            move(350, "l");


            move(1000, "f");
            intakeMotor.setPower(0);
            launcher.setPower(0);
        }
    }
    public void move(int time, String direction)
    {
        int lPower=0;
        int rPower=0;
        switch(direction)
        {
            case "f":
                lPower=1;
                rPower=-1;
                break;
            case "b":
                lPower=-1;
                rPower=1;
                break;
            case"l":
                lPower=-1;
                rPower=-1;
                break;
            case "r":
                lPower=1;
                rPower=1;
                break;
        }
        lMotor.setPower(lPower);
        rMotor.setPower(rPower);
        sleep(time);
        lMotor.setPower(0);
        rMotor.setPower(0);
    }
}



