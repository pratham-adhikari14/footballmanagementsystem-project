package Football_Management_system.model;

import java.time.LocalDate;
import java.util.Scanner;
import java.io.*; 

public class Match {

    private String team1;
    private String team2;
    private int team1Score;
    private int team2Score;
    private LocalDate matchDate;
    private String stadium;

    static final String FILE_NAME = "matches.txt";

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


    public String toFileString() {
        return team1 + "," + team2 + "," + team1Score + "," + team2Score + "," + matchDate + "," + stadium;
    }

   
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Match saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving match data.");
        }
    }

    
    public static void readFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No match data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- Match List ---");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Match m = new Match(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3]),
                        LocalDate.parse(data[4]),
                        data[5]
                );

                m.displayMatch();
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading match data.");
        }
    }

    
    public void inputMatchDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Team 1: ");
        team1 = sc.nextLine();

        System.out.print("Enter Team 2: ");
        team2 = sc.nextLine();

        System.out.print("Enter Team 1 Score: ");
        team1Score = sc.nextInt();

        System.out.print("Enter Team 2 Score: ");
        team2Score = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Match Date (YYYY-MM-DD): ");
        matchDate = LocalDate.parse(sc.nextLine());

        System.out.print("Enter Stadium: ");
        stadium = sc.nextLine();
    }

    public static void main(String[] args) {
        Match match = new Match();
        match.inputMatchDetails();
        match.saveToFile();      
        readFromFile();          
    }
}
