package model;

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

    // Getters
    public String getTeam1() { return team1; }
    public String getTeam2() { return team2; }
    public int getTeam1Score() { return team1Score; }
    public int getTeam2Score() { return team2Score; }
    public LocalDate getMatchDate() { return matchDate; }
    public String getStadium() { return stadium; }

    // Display
    public void displayMatch() {
        System.out.println("Match: " + team1 + " vs " + team2);
        System.out.println("Score: " + team1Score + " - " + team2Score);
        System.out.println("Date: " + matchDate);
        System.out.println("Stadium: " + stadium);
        System.out.println("-----------------------------");
    }
}