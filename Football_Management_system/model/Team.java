package Football_Management_system.model;

import java.util.Scanner;
import java.io.*; 

public class Team {

    private String name;
    private int members;

    static final String FILE_NAME = "teams.txt";

    public void inputTeam() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter team name: ");
        name = sc.nextLine();
        System.out.print("Enter number of members: ");
        members = sc.nextInt();
        sc.nextLine(); 
    }

    public void displayTeam() {
        System.out.println("Team Name: " + name);
        System.out.println("Number of Members: " + members);
        System.out.println("-----------------");
    }

  
    public String toFileString() {
        return name + "," + members;
    }

    
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Team saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving team data.");
        }
    }

   
    public static void readFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No team data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\n--- TEAM LIST ---");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Team t = new Team();
                t.name = data[0];
                t.members = Integer.parseInt(data[1]);
                t.displayTeam();
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error reading team data.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX_TEAMS = 100; 
        Team[] teams = new Team[MAX_TEAMS];
        int teamCount = 0;
        int choice;

        
        readFromFile();

        do {
            System.out.println("\n--- TEAM MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Team");
            System.out.println("2. View Teams");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    if (teamCount < MAX_TEAMS) {
                        Team t = new Team();
                        t.inputTeam();
                        t.saveToFile(); 
                        teams[teamCount] = t;
                        teamCount++;
                    } else {
                        System.out.println("Team limit reached!");
                    }
                    break;
                case 2:
                    readFromFile(); 
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
