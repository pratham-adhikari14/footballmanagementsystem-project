package dao;

import model.Coach;
import java.io.*;
import java.util.ArrayList;

public class CoachDAO {

    private static final String FILE_NAME = "coaches.txt";

    // ✅ SAVE COACH
    public static void saveCoach(Coach coach) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(coach.getId() + "," 
                    + coach.getName() + "," 
                    + coach.getAge() + "," 
                    + coach.getContact() + "," 
                    + coach.getTeamAssigned() + "," 
                    + coach.getExperience());

            bw.newLine();

            System.out.println("Coach saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving coach: " + e.getMessage());
        }
    }

    // ✅ READ ALL COACHES
    public static ArrayList<Coach> getAllCoaches() {

        ArrayList<Coach> coaches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 6) {
                    Coach c = new Coach(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            data[4],
                            data[5]
                    );

                    coaches.add(c);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No coach data found.");
        } catch (IOException e) {
            System.out.println("Error reading data: " + e.getMessage());
        }

        return coaches;
    }

    // ✅ DELETE COACH BY ID
    public static void deleteCoach(int coachId) {

        ArrayList<Coach> coaches = getAllCoaches();
        boolean found = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Coach c : coaches) {

                if (c.getId() != coachId) {
                    bw.write(c.getId() + "," 
                            + c.getName() + "," 
                            + c.getAge() + "," 
                            + c.getContact() + "," 
                            + c.getTeamAssigned() + "," 
                            + c.getExperience());
                    bw.newLine();
                } else {
                    found = true;
                }
            }

            if (found) {
                System.out.println("Coach deleted successfully.");
            } else {
                System.out.println("Coach not found.");
            }

        } catch (IOException e) {
            System.out.println("Error deleting coach: " + e.getMessage());
        }
    }
}