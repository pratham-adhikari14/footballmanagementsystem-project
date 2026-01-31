package Football_Management_system.dao;

import Football_Management_system.model.Team;
import java.io.*;
import java.util.ArrayList;

public class TeamDAO {
    private static final String FILE_NAME = "teams.txt";

    public static void saveTeam(Team team) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(team.getName() + "," + team.getMembers());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving team data.");
        }
    }

    public static ArrayList<Team> getAllTeams() {
        ArrayList<Team> teams = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Team t = new Team();
                t.setName(data[0]);
                t.setMembers(Integer.parseInt(data[1]));
                teams.add(t);
            }
        } catch (IOException e) {
            System.out.println("No team data available.");
        }
        return teams;
    }
}
