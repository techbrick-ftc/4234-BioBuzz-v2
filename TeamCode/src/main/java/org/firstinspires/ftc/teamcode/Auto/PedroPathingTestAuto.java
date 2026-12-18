package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.PedroPathing.Constants;

@Autonomous(name = "Pedro Pathing Test Auto", group = "Autonomous")
public class PedroPathingTestAuto extends OpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(66.6988, 13.6945, 90);
    private final Pose path1Pose = poseFactory.of(79.1232, 40.4866, -92.8392);
    private final Pose path1Control1 = poseFactory.of(0, 12.2651, 0);
    private final Pose path1Control2 = poseFactory.of(3.2128, 77.9932, 0);
    private final Pose path1Control3 = poseFactory.of(23.2661, 137.822, 0);
    private final Pose path1Control4 = poseFactory.of(83.7624, 134.0304, 0);
    private final Pose point2 = poseFactory.of(116.1377, 94.7465, 102.0606);
    private final Pose point2Control1 = poseFactory.of(78.1558, 17.3374, 0);
    private final Pose point2Control2 = poseFactory.of(133.9583, 11.3411, 0);
    private final Pose point3 = poseFactory.of(84.1294, 31.7759, -72.2335);
    private final Pose point3Control1 = poseFactory.of(105.7458, 133.6625, 0);
    private final Pose point3Control2 = poseFactory.of(54.0324, 125.7057, 0);
    private final Pose point4 = poseFactory.of(67.5333, 13.3631, 6.3387);
    private final Pose point4Control1 = poseFactory.of(92.5054, 16.1371, 0);

    private Path path1;
    private Path path2;
    private Path path3;
    private Path path4;

    private enum PathState {
        PATH_1,
        PATH_2,
        PATH_3,
        PATH_4,
        IDLE
    }

    private PathState pathState = PathState.PATH_1;

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1Control3, path1Control4, path1Pose).tangent();
    }

    public Path path2() {
        return Paths.curve(path1Pose, point2Control1, point2Control2, point2).tangent();
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3Control2, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4).reverseTangent();
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(start);

        path1 = path1();
        path2 = path2();
        path3 = path3();
        path4 = path4();

        telemetry.addLine("Pedro Pathing Test Auto Initialized");
        telemetry.update();
    }

    @Override
    public void start() {
        follower.setPose(start);
        follower.follow(path1);
        pathState = PathState.PATH_1;
    }

    @Override
    public void loop() {
        follower.update();

        switch (pathState) {
            case PATH_1:
                if (!follower.isBusy()) {
                    follower.follow(path2);
                    pathState = PathState.PATH_2;
                }
                break;
            case PATH_2:
                if (!follower.isBusy()) {
                    follower.follow(path3);
                    pathState = PathState.PATH_3;
                }
                break;
            case PATH_3:
                if (!follower.isBusy()) {
                    follower.follow(path4);
                    pathState = PathState.PATH_4;
                }
                break;
            case PATH_4:
                if (!follower.isBusy()) {
                    pathState = PathState.IDLE;
                }
                break;
            case IDLE:
                break;
        }

        if (follower.pose() != null) {
            telemetry.addData("Path State", pathState);
            telemetry.addData("X", follower.pose().x());
            telemetry.addData("Y", follower.pose().y());
            telemetry.addData("Heading (Deg)", Math.toDegrees(follower.pose().heading()));
        }
        telemetry.update();
    }
}
