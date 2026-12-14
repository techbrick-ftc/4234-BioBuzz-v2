package org.firstinspires.ftc.teamcode.Systems;

public class SubData {

    public static enum Team {
        RED,
        BLUE,
        UNDEFINED,
        NONE
    }

    public enum Blame {
        AUTO,
        TELEOP,
        UNDEFINED,
        MISC
    }

    public static Team team = Team.UNDEFINED;
    public static Blame blame = Blame.UNDEFINED;


    // The following methods are related to team color and may be called from any OPMode that has imported SubData.
    public static void setTeam(Team team, Blame blame) {
        SubData.team = team;
        SubData.blame = blame;
    }

    public static Team recallTeam() {
        return team;
    }

    public static Blame getTeamBlame() {
        return blame;
    }

}

