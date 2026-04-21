package dao;

import model.Stadium;   // ✅ FIXED import
import java.io.*;
import java.util.ArrayList;

public class StadiumDAO {

    private static final String FILE_NAME = "stadiums.txt";

    // ✅ SAVE
    public static void saveStadium(Stadium stadium) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(stadium.getId() + "," 
                    + stadium.getName() + "," 
                    + stadium.getLocation() + "," 
                    + stadium.getCapacity() + "," 
                    + stadium.isAvailable());

            bw.newLine();

            System.out.println("Stadium saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving stadium: " + e.getMessage());
        }
    }

    // ✅ READ ALL
    public static ArrayList<Stadium> getAllStadiums() {

        ArrayList<Stadium> stadiums = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // ✅ Prevent crash
                if (data.length == 5) {
                    Stadium s = new Stadium(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            Integer.parseInt(data[3]),
                            Boolean.parseBoolean(data[4])
                    );

                    stadiums.add(s);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No stadium data found.");
        } catch (IOException e) {
            System.out.println("Error reading stadium data: " + e.getMessage());
        }

        return stadiums;
    }

    // ✅ DELETE STADIUM BY ID
    public static void deleteStadium(int id) {

        ArrayList<Stadium> stadiums = getAllStadiums();
        boolean found = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Stadium s : stadiums) {

                if (s.getId() != id) {

                    bw.write(s.getId() + "," 
                            + s.getName() + "," 
                            + s.getLocation() + "," 
                            + s.getCapacity() + "," 
                            + s.isAvailable());

                    bw.newLine();

                } else {
                    found = true;
                }
            }

            if (found) {
                System.out.println("Stadium deleted successfully.");
            } else {
                System.out.println("Stadium not found.");
            }

        } catch (IOException e) {
            System.out.println("Error deleting stadium: " + e.getMessage());
        }
    }
}