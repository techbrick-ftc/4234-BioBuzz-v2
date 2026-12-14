package org.firstinspires.ftc.teamcode.Systems;

public class SubData {

    public static enum Team {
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

    // Used to check whether the team color was set automatically or during TeleOP
    public static Blame getTeamBlame() {
        return blame;
    }

}

