package dao;

import model.Club;
import java.io.*;
import java.util.ArrayList;

public class ClubDAO {
    private static final String FILE_NAME = "clubs.txt";

    // SAVE CLUB
    public static void saveClub(Club club) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(club.getId() + "," + club.getName() + "," + club.getOwner() + "," + club.getBudget() + "," + club.getFacilities());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving club.");
        }
    }

    // GET ALL CLUBS
    public static ArrayList<Club> getAllClubs() {
        ArrayList<Club> clubs = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Club c = new Club(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4]
                );

                clubs.add(c);
            }
        } catch (IOException e) {
            System.out.println("No data found.");
        }

        return clubs;
    }

    // DELETE CLUB
    public static void deleteClub(int id) {
        ArrayList<Club> clubs = getAllClubs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Club c : clubs) {
                if (c.getId() != id) {
                    bw.write(c.getId() + "," + c.getName() + "," + c.getOwner() + "," + c.getBudget() + "," + c.getFacilities());
                    bw.newLine();
                }
            }
            System.out.println("Club deleted successfully.");
        } catch (IOException e) {
            System.out.println("Error deleting club.");
        }
    }
}