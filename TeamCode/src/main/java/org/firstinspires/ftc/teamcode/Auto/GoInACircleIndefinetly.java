package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.PedroPathing.Constants;

@Autonomous(name = "Go In A Circle Indefinitely", group = "Autonomous")
public class GoInACircleIndefinetly extends LinearOpMode {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(43.2884, 13.3522, 90);
    private final Pose end = poseFactory.of(43.3, 13.4, -179.0744);
    private final Pose path1Control1 = poseFactory.of(20.9336, 11.3604, 0);
    private final Pose path1Control2 = poseFactory.of(14.4532, 43.6601, 0);
    private final Pose mid = poseFactory.of(39.6253, 45.54595, 0);
    private final Pose path1Control3 = poseFactory.of(64.7974, 47.4318, 0);
    private final Pose path1Control4 = poseFactory.of(80.4244, 13.9998, 0);

    @Override
    public void runOpMode() throws InterruptedException {
        Follower follower = Constants.create(hardwareMap);
        follower.setPose(start);

        Path circlePart1 = Paths.curve(start, path1Control1, path1Control2, mid).tangent();
        Path circlePart2 = Paths.curve(mid, path1Control3, path1Control4, end).tangent();

        telemetry.addLine("Initialized. Ready to start circle consistency test.");
        telemetry.update();

        waitForStart();

        follower.setPose(start);

        ElapsedTime totalTimer = new ElapsedTime();
        totalTimer.reset();

        final double MAX_RUN_TIME_SECONDS = 30 * 60; // 30 minutes
        final double PAUSE_DURATION_SECONDS = 2;
        final int LAPS_PER_CYCLE = 5;

        int totalLapsCompleted = 0;
        int currentCycle = 1;

        while (opModeIsActive() && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
            // Run 5 laps in this cycle
            for (int lap = 1; lap <= LAPS_PER_CYCLE; lap++) {
                if (!opModeIsActive() || totalTimer.seconds() >= MAX_RUN_TIME_SECONDS) {
                    break;
                }

                // Part 1: Start to Mid
                follower.follow(circlePart1);
                while (opModeIsActive() && follower.isBusy() && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
                    follower.update();

                    telemetry.addData("Status", "Following Circle Part 1 (Tangential)");
                    telemetry.addData("Cycle", currentCycle);
                    telemetry.addData("Lap in Cycle", lap + " / " + LAPS_PER_CYCLE);
                    telemetry.addData("Total Laps Completed", totalLapsCompleted);
                    telemetry.addData("Elapsed Time (s)", "%.1f / 1800.0s", totalTimer.seconds());
                    telemetry.addData("Pose X", follower.localizer.pose().x());
                    telemetry.addData("Pose Y", follower.localizer.pose().y());
                    telemetry.addData("Pose Heading (deg)", Math.toDegrees(follower.localizer.pose().heading()));
                    telemetry.update();
                }

                if (!opModeIsActive() || totalTimer.seconds() >= MAX_RUN_TIME_SECONDS) {
                    break;
                }

                // Part 2: Mid to End
                follower.follow(circlePart2);
                while (opModeIsActive() && follower.isBusy() && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
                    follower.update();

                    telemetry.addData("Status", "Following Circle Part 2 (Tangential)");
                    telemetry.addData("Cycle", currentCycle);
                    telemetry.addData("Lap in Cycle", lap + " / " + LAPS_PER_CYCLE);
                    telemetry.addData("Total Laps Completed", totalLapsCompleted);
                    telemetry.addData("Elapsed Time (s)", "%.1f / 1800.0s", totalTimer.seconds());
                    telemetry.addData("Pose X", follower.localizer.pose().x());
                    telemetry.addData("Pose Y", follower.localizer.pose().y());
                    telemetry.addData("Pose Heading (deg)", Math.toDegrees(follower.localizer.pose().heading()));
                    telemetry.update();
                }

                if (opModeIsActive() && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
                    totalLapsCompleted++;
                }
            }

            // After 5 laps, pause for 15 seconds if opmode is still active and 30m limit not reached
            if (opModeIsActive() && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
                ElapsedTime pauseTimer = new ElapsedTime();
                pauseTimer.reset();

                follower.hold(end);

                while (opModeIsActive() && pauseTimer.seconds() < PAUSE_DURATION_SECONDS && totalTimer.seconds() < MAX_RUN_TIME_SECONDS) {
                    follower.update();

                    telemetry.addData("Status", "Pausing (15s break between cycles)");
                    telemetry.addData("Pause Progress (s)", "%.1f / 15.0s", pauseTimer.seconds());
                    telemetry.addData("Cycle Completed", currentCycle);
                    telemetry.addData("Total Laps Completed", totalLapsCompleted);
                    telemetry.addData("Elapsed Time (s)", "%.1f / 1800.0s", totalTimer.seconds());
                    telemetry.addData("Pose X", follower.localizer.pose().x());
                    telemetry.addData("Pose Y", follower.localizer.pose().y());
                    telemetry.addData("Pose Heading (deg)", Math.toDegrees(follower.localizer.pose().heading()));
                    telemetry.update();
                }

                currentCycle++;
            }
        }

        telemetry.addData("Status", "Test Finished");
        telemetry.addData("Total Laps Completed", totalLapsCompleted);
        telemetry.addData("Total Run Time (s)", "%.1f", totalTimer.seconds());
        telemetry.update();
    }
}
