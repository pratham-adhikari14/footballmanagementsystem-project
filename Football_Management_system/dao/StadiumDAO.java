package Football_Management_system.dao;

import Football_Management_system.model.Stadium;
import java.io.*;
import java.util.ArrayList;

public class StadiumDAO {
    private static final String FILE_NAME = "stadiums.txt";

    public static void saveStadium(Stadium stadium) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(stadium.getId() + "," + stadium.getName() + "," + stadium.getLocation() + "," + stadium.getCapacity() + "," + stadium.isAvailable());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving stadium data.");
        }
    }

    public static ArrayList<Stadium> getAllStadiums() {
        ArrayList<Stadium> stadiums = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Stadium s = new Stadium(Integer.parseInt(data[0]), data[1], data[2], Integer.parseInt(data[3]), Boolean.parseBoolean(data[4]));
                stadiums.add(s);
            }
        } catch (IOException e) {
            System.out.println("No stadium data available.");
        }
        return stadiums;
    }
}
