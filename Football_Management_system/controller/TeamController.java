package Football_Management_system.controller;

import java.util.Scanner;
import java.io.*;  

class Team {
    String teamName;
    String coachName;
    String captainName;

    Team(String teamName, String coachName, String captainName) {
        this.teamName = teamName;
        this.coachName = coachName;
        this.captainName = captainName;
    }

    void display() {
        System.out.println("Team Name  : " + teamName);
        System.out.println("Coach Name : " + coachName);
        System.out.println("Captain   : " + captainName);
        System.out.println("-------------------------");
    }

   
    String toFileString() {
        return teamName + "," + coachName + "," + captainName;
    }
}

public class TeamController {

    static final String FILE_NAME = "teams.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Team Controller Menu ---");
            System.out.println("1. Add Team");
            System.out.println("2. View Teams");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter team name: ");
                        String teamName = sc.nextLine();

                        System.out.print("Enter coach name: ");
                        String coachName = sc.nextLine();

                        System.out.print("Enter captain name: ");
                        String captainName = sc.nextLine();

                        Team team = new Team(teamName, coachName, captainName);

                       
                        FileWriter fw = new FileWriter(FILE_NAME, true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write(team.toFileString());
                        bw.newLine();
                        bw.close();

                        System.out.println("✅ Team saved to file successfully!");

                    } catch (IOException e) {
                        System.out.println("❌ Error writing to file.");
                    }
                    break;

                case 2:
                    try {
                        File file = new File(FILE_NAME);

                        if (!file.exists()) {
                            System.out.println("No teams available.");
                            break;
                        }

                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;

                        System.out.println("\n--- Team List ---");

                        while ((line = br.readLine()) != null) {
                            String[] data = line.split(",");

                            Team team = new Team(
                                    data[0],
                                    data[1],
                                    data[2]
                            );

                            team.display();
                        }

                        br.close();

                    } catch (IOException e) {
                        System.out.println("❌ Error reading from file.");
                    }
                    break;

                case 3:
                    System.out.println("Program closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
