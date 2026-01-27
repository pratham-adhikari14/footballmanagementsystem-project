package Football_Management_system.model;

import java.time.LocalDate;

public class Match {

    private String team1;
    private String team2;
    private int team1Score;
    private int team2Score;
    private LocalDate matchDate;
    private String stadium;

    
    public Match() {}

   
    public Match(String team1, String team2, int team1Score, int team2Score, LocalDate matchDate, String stadium) {
        this.team1 = team1;
        this.team2 = team2;
        this.team1Score = team1Score;
        this.team2Score = team2Score;
        this.matchDate = matchDate;
        this.stadium = stadium;
    }

   
    public String getTeam1() { return team1; }
    public void setTeam1(String team1) { this.team1 = team1; }

    public String getTeam2() { return team2; }
    public void setTeam2(String team2) { this.team2 = team2; }

    public int getTeam1Score() { return team1Score; }
    public void setTeam1Score(int team1Score) { this.team1Score = team1Score; }

    public int getTeam2Score() { return team2Score; }
    public void setTeam2Score(int team2Score) { this.team2Score = team2Score; }

    public LocalDate getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDate matchDate) { this.matchDate = matchDate; }

    public String getStadium() { return stadium; }
    public void setStadium(String stadium) { this.stadium = stadium; }

    
    public void displayMatch() {
        System.out.println("Match: " + team1 + " vs " + team2);
        System.out.println("Score: " + team1Score + " - " + team2Score);
        System.out.println("Date: " + matchDate);
        System.out.println("Stadium: " + stadium);
        System.out.println("-----------------------------");
    }

   
    public static void main(String[] args) {
       
        Match match1 = new Match("Team A", "Team B", 3, 2, LocalDate.of(2026, 1, 24), "National Stadium");
        Match match2 = new Match();
        match2.setTeam1("Team C");
        match2.setTeam2("Team D");
        match2.setTeam1Score(1);
        match2.setTeam2Score(1);
        match2.setMatchDate(LocalDate.of(2026, 2, 10));
        match2.setStadium("City Stadium");

        
        match1.displayMatch();
        match2.displayMatch();
    }
}
