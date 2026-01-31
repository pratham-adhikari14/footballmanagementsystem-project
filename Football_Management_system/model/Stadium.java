package Football_Management_system.model;

import java.util.Scanner;
import java.io.*;

public class Stadium {
    int id;
    String name;
    String location;
    int capacity;
    boolean available;

    static final String FILE_NAME = "stadiums.txt";

    public Stadium() {
    }

    public Stadium(int id, String name, String location, int capacity, boolean available) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.available = available;
    }

    public void displayStadium() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Capacity: " + capacity);
        System.out.println("Available: " + available);
        System.out.println("-------------------------");
    }

    public void inputStadiumDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Stadium ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Stadium Name: ");
        name = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();

        System.out.print("Enter Capacity: ");
        capacity = sc.nextInt();
        sc.nextLine();

        System.out.print("Is Stadium Available? (true/false): ");
        available = sc.nextBoolean();
    }

   
    public String toFileString() {
        return id + "," + name + "," + location + "," + capacity + "," + available;
    }


    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Stadium saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving stadium data.");
        }
    }

   
    public static void readFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No stadium data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- Stadium List ---");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Stadium s = new Stadium(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Boolean.parseBoolean(data[4])
                );
                s.displayStadium();
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading stadium data.");
        }
    }

    public static void main(String[] args) {
        Stadium stadium = new Stadium();
        stadium.inputStadiumDetails();
        stadium.saveToFile();  
        readFromFile();        
    }
}
