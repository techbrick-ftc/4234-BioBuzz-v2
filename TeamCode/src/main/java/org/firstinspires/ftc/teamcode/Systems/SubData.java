package org.firstinspires.ftc.teamcode.Systems;

public class SubData {

    public static double robotHeadingAng = 0; // TODO: May need to change to Math.PI/2

    public enum Team {
        RED,
        BLUE,
        NONE,
        UNDEFINED
    }

    public enum Blame {
        AUTO,
        TELEOP,
        MISC,
        UNDEFINED
    }

    // TODO: The seesaw will always start with the same side up for both colors, so it may be possible to set this to a non-undefined val by default
    public enum Seesaw {
        GARDEN_SIDE_UP,
        LOADING_ZONE_SIDE_UP,
        UNDEFINED
    }

    // Init persistent enums to undefined
    public static Team team = Team.UNDEFINED;
    public static Blame blame = Blame.UNDEFINED;
    public static Seesaw seesaw = Seesaw.UNDEFINED;


    // The following methods are related to team color and may be called from any OPMode that has imported SubData.
    public static void setTeam(Team team, Blame blame) {
        SubData.team = team;
        SubData.blame = blame;
    }

    public static Team recallTeam() {
        return team;
    }

    // Used to check whether the team color was set automatically or during TeleOP
    public static Blame getTeamBlame() {
        return blame;
    }

    // Methods for storing saw position
    public static void setSaw(Seesaw saw) {
        SubData.seesaw = saw;
    }

    public static Seesaw getSaw() {
        return seesaw;
    }

    // Methods for storing robot pose from auto (note: pose data is stored by PinPoint persistently, so this may not be entirely necessary)
    public static void saveHeading(double heading) {
        robotHeadingAng = heading;
    }

    public static double recallHeading() {
        return robotHeadingAng;
    }

}

