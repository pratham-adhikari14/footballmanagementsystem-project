package Football_Management_system.src.main.java.com.example.Football_management.model;



public class Match {
    private String teamA;
    private String teamB;
    private String date;

    public Match(String teamA, String teamB, String date) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.date = date;
    }

    public String getTeamA() {
        return teamA;
    }

    public String getTeamB() {
        return teamB;
    }

    public String getDate() {
        return date;
    }

    public void display() {
        System.out.println(teamA + " vs " + teamB);
        System.out.println("Date: " + date);
    }
}



