package Football_Management_system.src.main.java.com.example.Football_management.model;


public class Team {
    private String teamName;
    private String coachName;

    public Team(String teamName, String coachName) {
        this.teamName = teamName;
        this.coachName = coachName;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getCoachName() {
        return coachName;
    }

    public void display() {
        System.out.println("Team Name: " + teamName);
        System.out.println("Coach: " + coachName);
    }
}