package dao;

import model.Team;   // ✅ FIXED import
import java.io.*;
import java.util.ArrayList;

public class TeamDAO {

    private static final String FILE_NAME = "teams.txt";

    // ✅ SAVE TEAM
    public static void saveTeam(Team team) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(team.getName() + "," + team.getMembers());
            bw.newLine();

            System.out.println("Team saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving team: " + e.getMessage());
        }
    }

    // ✅ GET ALL TEAMS
    public static ArrayList<Team> getAllTeams() {

        ArrayList<Team> teams = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // ✅ Prevent crash
                if (data.length == 2) {
                    Team t = new Team(data[0], Integer.parseInt(data[1]));
                    teams.add(t);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No team data found.");
        } catch (IOException e) {
            System.out.println("Error reading team data: " + e.getMessage());
        }

        return teams;
    }

    // ✅ DELETE TEAM BY NAME
    public static void deleteTeam(String name) {

        ArrayList<Team> teams = getAllTeams();
        boolean found = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Team t : teams) {

                if (!t.getName().equalsIgnoreCase(name)) {

                    bw.write(t.getName() + "," + t.getMembers());
                    bw.newLine();

                } else {
                    found = true;
                }
            }

            if (found) {
                System.out.println("Team deleted successfully.");
            } else {
                System.out.println("Team not found.");
            }

        } catch (IOException e) {
            System.out.println("Error deleting team: " + e.getMessage());
        }
    }
}