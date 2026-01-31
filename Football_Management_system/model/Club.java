package Football_Management_system.model;

import java.util.Scanner;
import java.io.*;   

public class Club {
    int id;
    String name;
    String owner;
    int budget;
    String facilities;

    static final String FILE_NAME = "clubs.txt";

    public Club() {
    }

    public Club(int id, String name, String owner, int budget, String facilities) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.budget = budget;
        this.facilities = facilities;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public int getBudget() { return budget; }
    public void setBudget(int budget) { this.budget = budget; }
    public String getFacilities() { return facilities; }
    public void setFacilities(String facilities) { this.facilities = facilities; }

    public void displayClub() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Owner: " + owner);
        System.out.println("Budget: $" + budget);
        System.out.println("Facilities: " + facilities);
        System.out.println("-------------------------");
    }

    public void inputClubDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Club ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Club Name: ");
        name = sc.nextLine();

        System.out.print("Enter Owner Name: ");
        owner = sc.nextLine();

        System.out.print("Enter Budget: ");
        budget = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Facilities: ");
        facilities = sc.nextLine();
    }

    
    public String toFileString() {
        return id + "," + name + "," + owner + "," + budget + "," + facilities;
    }

   
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("✅ Club saved to file successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving club to file.");
        }
    }

    
    public static void readFromFile() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("No club data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- Club List ---");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Club club = new Club(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4]
                );

                club.displayClub();
            }

            br.close();

        } catch (IOException e) {
            System.out.println("❌ Error reading club file.");
        }
    }

    public static void main(String[] args) {
        Club club = new Club();
        club.inputClubDetails();
        club.saveToFile();        
        readFromFile();           
    }
}
