package Football_Management_system.controller;
import java.util.Scanner;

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
}

public class TeamController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Team[] teams = new Team[5]; 
        int count = 0;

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
                    if (count >= 5) {
                        System.out.println("❌ Team limit reached!");
                        break;
                    }

                    System.out.print("Enter team name: ");
                    String teamName = sc.nextLine();

                    System.out.print("Enter coach name: ");
                    String coachName = sc.nextLine();

                    System.out.print("Enter captain name: ");
                    String captainName = sc.nextLine();

                    teams[count] = new Team(teamName, coachName, captainName);
                    count++;

                    System.out.println("✅ Team added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No teams available.");
                    } else {
                        System.out.println("\n--- Team List ---");
                        for (int i = 0; i < count; i++) {
                            teams[i].display();
                        }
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
