package Football_Management_system.src.main.java.com.example.Football_management.model;
public class Report {
    private String teamName;
    private int wins;
    private int losses;

    public Report(String teamName, int wins, int losses) {
        this.teamName = teamName;
        this.wins = wins;
        this.losses = losses;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void display() {
        System.out.println("=== Team Report ===");
        System.out.println("Team: " + teamName);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
    }
}

