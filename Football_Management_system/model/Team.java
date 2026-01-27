package Football_Management_system.model;
import java.util.Scanner;


public class Team {

  
    private String name;
    private int members;

   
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
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX_TEAMS = 100; 
        Team[] teams = new Team[MAX_TEAMS];
        int teamCount = 0;
        int choice;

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
                        teams[teamCount] = t;
                        teamCount++;
                    } else {
                        System.out.println("Team limit reached!");
                    }
                    break;
                case 2:
                    if (teamCount == 0) {
                        System.out.println("No teams available.");
                    } else {
                        for (int i = 0; i < teamCount; i++) {
                            teams[i].displayTeam();
                            System.out.println("-----------------");
                        }
                    }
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
