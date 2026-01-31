package Football_Management_system.dao;



import Football_Management_system.model.Match;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class MatchDAO {
    private static final String FILE_NAME = "matches.txt";

    public static void saveMatch(Match match) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(match.getTeam1() + "," + match.getTeam2() + "," + match.getTeam1Score() + "," + match.getTeam2Score() + "," + match.getMatchDate() + "," + match.getStadium());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving match data.");
        }
    }

    public static ArrayList<Match> getAllMatches() {
        ArrayList<Match> matches = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Match m = new Match(data[0], data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]), LocalDate.parse(data[4]), data[5]);
                matches.add(m);
            }
        } catch (IOException e) {
            System.out.println("No match data available.");
        }
        return matches;
    }
}
