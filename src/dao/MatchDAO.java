package dao;

import model.Match;   // ✅ FIXED import
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class MatchDAO {

    private static final String FILE_NAME = "matches.txt";

    // ✅ SAVE MATCH
    public static void saveMatch(Match match) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(match.getTeam1() + "," 
                    + match.getTeam2() + "," 
                    + match.getTeam1Score() + "," 
                    + match.getTeam2Score() + "," 
                    + match.getMatchDate() + "," 
                    + match.getStadium());

            bw.newLine();

            System.out.println("Match saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving match: " + e.getMessage());
        }
    }

    // ✅ GET ALL MATCHES
    public static ArrayList<Match> getAllMatches() {

        ArrayList<Match> matches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // ✅ Prevent crash
                if (data.length == 6) {
                    Match m = new Match(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Integer.parseInt(data[3]),
                            LocalDate.parse(data[4]),
                            data[5]
                    );

                    matches.add(m);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No match data found.");
        } catch (IOException e) {
            System.out.println("Error reading match data: " + e.getMessage());
        }

        return matches;
    }

    // ✅ DELETE MATCH (by team1 + date)
    public static void deleteMatch(String team1, LocalDate date) {

        ArrayList<Match> matches = getAllMatches();
        boolean found = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Match m : matches) {

                if (!(m.getTeam1().equalsIgnoreCase(team1) && m.getMatchDate().equals(date))) {

                    bw.write(m.getTeam1() + "," 
                            + m.getTeam2() + "," 
                            + m.getTeam1Score() + "," 
                            + m.getTeam2Score() + "," 
                            + m.getMatchDate() + "," 
                            + m.getStadium());

                    bw.newLine();
                } else {
                    found = true;
                }
            }

            if (found) {
                System.out.println("Match deleted successfully.");
            } else {
                System.out.println("Match not found.");
            }

        } catch (IOException e) {
            System.out.println("Error deleting match: " + e.getMessage());
        }
    }
}