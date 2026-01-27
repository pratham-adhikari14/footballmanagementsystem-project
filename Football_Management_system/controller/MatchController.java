package Football_Management_system.controller;
import java.util.Scanner;

class Match {
    String team1;
    String team2;
    int score1;
    int score2;
    String date;

    Match(String team1, String team2, int score1, int score2, String date) {
        this.team1 = team1;
        this.team2 = team2;
        this.score1 = score1;
        this.score2 = score2;
        this.date = date;
    }

    void display() {
        System.out.println("Match Date : " + date);
        System.out.println(team1 + " " + score1 + " - " + score2 + " " + team2);

        if (score1 > score2) {
            System.out.println("Winner: " + team1);
        } else if (score2 > score1) {
            System.out.println("Winner: " + team2);
        } else {
            System.out.println("Result: Draw");
        }
        System.out.println("-------------------------");
    }
}

public class MatchController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Match[] matches = new Match[5]; 
        int count = 0;

        while (true) {
            System.out.println("\n--- Match Controller Menu ---");
            System.out.println("1. Add Match");
            System.out.println("2. View Matches");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count >= 5) {
                        System.out.println("❌ Match list is full!");
                        break;
                    }

                    System.out.print("Enter Team 1 name: ");
                    String team1 = sc.nextLine();

                    System.out.print("Enter Team 2 name: ");
                    String team2 = sc.nextLine();

                    System.out.print("Enter Team 1 score: ");
                    int score1 = sc.nextInt();

                    System.out.print("Enter Team 2 score: ");
                    int score2 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Match Date: ");
                    String date = sc.nextLine();

                    matches[count] = new Match(team1, team2, score1, score2, date);
                    count++;

                    System.out.println("✅ Match added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No matches available.");
                    } else {
                        System.out.println("\n--- Match Results ---");
                        for (int i = 0; i < count; i++) {
                            matches[i].display();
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


