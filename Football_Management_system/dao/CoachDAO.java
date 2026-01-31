
package Football_Management_system.dao;

import Football_Management_system.model.Coach;
import java.io.*;
import java.util.ArrayList;

public class CoachDAO {
    private static final String FILE_NAME = "coaches.txt";

    public static void saveCoach(Coach coach) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(coach.getId() + "," + coach.getName() + "," + coach.getAge() + "," + coach.getContact() + "," + coach.getTeamAssigned() + "," + coach.getExperience());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving coach data.");
        }
    }

    public static ArrayList<Coach> getAllCoaches() {
        ArrayList<Coach> coaches = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Coach c = new Coach(Integer.parseInt(data[0]), data[1], Integer.parseInt(data[2]), data[3], data[4], data[5]);
                coaches.add(c);
            }
        } catch (IOException e) {
            System.out.println("No coach data available.");
        }
        return coaches;
    }
}

