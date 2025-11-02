package PastCode;

public class TensorFlow {

    private void initTfod() {

        tfod = TfodProcessor.easyCreateWithDefaults();

        if (USE_WEBCAM) {
            visionPortal = VisionPortal.easyCreateWithDefaults(
                    hardwareMap.get(WebcamName.class, "Webcam 1"), tfod);
        } else {
            visionPortal = VisionPortal.easyCreateWithDefaults(
                    BuiltinCameraDirection.BACK, tfod);
        }

    }



    private void telemetryTfod() {

        List<Recognition> currentRecognitions = tfod.getRecognitions();
        telemetry.addData("# Objects Detected", currentRecognitions.size());

        for (Recognition recognition : currentRecognitions) {
            double x = (recognition.getLeft() + recognition.getRight()) / 2 ;
            double y = (recognition.getTop()  + recognition.getBottom()) / 2 ;

            telemetry.addData(""," ");
            telemetry.addData("Image", "%s (%.0f %% Conf.)", recognition.getLabel(), recognition.getConfidence() * 100);
            telemetry.addData("- Position", "%.0f / %.0f", x, y);
            telemetry.addData("- Size", "%.0f x %.0f", recognition.getWidth(), recognition.getHeight());
        }

    }


package org.firstinspires.ftc.teamcode;

//Imports Lost

    @Autonomous

    public class Duplicate extends LinearOpMode {
        private Blinker control_Hub;
        private IMU imu;
        private DcMotor RFmotor;
        private DcMotor LFmotor;
        private DcMotor RBmotor;
        private DcMotor LBmotor;
        private AprilTagProcessor aprilTag;
        private VisionPortal visionPortal;

        private static final boolean USE_WEBCAM = true;

        public void forward(int time){
            RFmotor.setPower(1);
            RBmotor.setPower(1);
            LBmotor.setPower(1);
            LFmotor.setPower(1);
            sleep(time*100);
            RFmotor.setPower(0);
            RBmotor.setPower(0);
            LBmotor.setPower(0);
            LFmotor.setPower(0);
        }

        public void backward(int time){
            RFmotor.setPower(-1);
            RBmotor.setPower(-1);
            LBmotor.setPower(-1);
            LFmotor.setPower(-1);
            sleep(time*100);
            RFmotor.setPower(0);
            RBmotor.setPower(0);
            LBmotor.setPower(0);
            LFmotor.setPower(0);
        }

        public void turnLeft(int time){
            RFmotor.setPower(1);
            RBmotor.setPower(1);
            LBmotor.setPower(-1);
            LFmotor.setPower(-1);
            sleep(time*100);
            RFmotor.setPower(0);
            RBmotor.setPower(0);
            LBmotor.setPower(0);
            LFmotor.setPower(0);
        }

        public void turnRight(int time){
            RFmotor.setPower(-1);
            RBmotor.setPower(-1);
            LBmotor.setPower(1);
            LFmotor.setPower(1);
            sleep(time*100);
            RFmotor.setPower(0);
            RBmotor.setPower(0);
            LBmotor.setPower(0);
            LFmotor.setPower(0);
        }


        private void initAprilTag() {
            aprilTag = new AprilTagProcessor.Builder()
                    .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                    .setTagLibrary(AprilTagGameDatabase.getCenterStageTagLibrary())
                    .setDrawAxes(true)
                    .setDrawCubeProjection(true)
                    .setDrawTagID(true)
                    .setDrawTagOutline(true)
                    .build();
            //aprilTag.setDecimation(5);

            VisionPortal.Builder builder = new VisionPortal.Builder();

            if (USE_WEBCAM) {
                builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
            } else {
                builder.setCamera(BuiltinCameraDirection.BACK);
            }

            builder.enableLiveView(true);
            builder.addProcessor(aprilTag);

            visionPortal = builder.build();
            visionPortal.setProcessorEnabled(aprilTag, true);

        }

        private AprilTagDetection getTag(){
            List<AprilTagDetection> currentDetections = aprilTag.getDetections();

            if (currentDetections.size() == 0) return null;

            return currentDetections.get(0);
        }

        private double getTagX(){
            AprilTagDetection current = getTag();

            if(current != null) return current.center.x;

            return 0;
        }

        private double getTagY(){
            AprilTagDetection current = getTag();

            if(current != null) return current.center.y;

            return 0;
        }

        private double getPoseZ(){
            AprilTagDetection current = getTag();

            if(current != null && current.ftcPose != null) return current.ftcPose.z;

            return 0;
        }

        @Override
        public void runOpMode() {

            initAprilTag();

            control_Hub = hardwareMap.get(Blinker.class, "Control Hub");
            imu = hardwareMap.get(IMU.class, "imu");
            RFmotor = hardwareMap.get(DcMotor.class, "RFmotor");
            RBmotor = hardwareMap.get(DcMotor.class, "RBmotor");
            LFmotor = hardwareMap.get(DcMotor.class, "LFmotor");
            LBmotor = hardwareMap.get(DcMotor.class, "LBmotor");
            RFmotor.setDirection(DcMotor.Direction.REVERSE);
            RBmotor.setDirection(DcMotor.Direction.REVERSE);

            telemetry.addData("Status", "Initialized");
            telemetry.update();

            waitForStart();
            while (!isStopRequested() && opModeIsActive())
            {
            /*
            if (getTag() != null)
            {
                AprilTagDetection tag = aprilTag.getDetections().get(0);
                telemetry.addData("X:",tag.ftcPose.x);
                telemetry.addData("Y:",tag.ftcPose.y);
                telemetry.addData("Z:",tag.ftcPose.z);
                telemetry.addData("Roll:",tag.ftcPose.roll);
                telemetry.addData("Pitch:",tag.ftcPose.pitch);
                telemetry.addData("Yaw:",tag.ftcPose.yaw);
                telemetry.update();

                RFmotor.setPower(0);
                RBmotor.setPower(0);
                LBmotor.setPower(0);
                LFmotor.setPower(0);
            }
            else{
                telemetry.addLine("Oof");
                telemetry.update();
            }
        */

                forward(5);
                break;

            }


        }
