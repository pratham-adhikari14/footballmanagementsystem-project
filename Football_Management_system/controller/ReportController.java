package Football_Management_system.controller;
import java.util.Scanner;

class Match {
    String team1;
    String team2;
    int score1;
    int score2;

    Match(String team1, String team2, int score1, int score2) {
        this.team1 = team1;
        this.team2 = team2;
        this.score1 = score1;
        this.score2 = score2;
    }
}

public class ReportController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Match[] matches = new Match[5];
        int count = 0;

        while (true) {
            System.out.println("\n--- Report Controller Menu ---");
            System.out.println("1. Add Match Result");
            System.out.println("2. View Match Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (count >= 5) {
                        System.out.println("❌ Match limit reached!");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter Team 1 name: ");
                    String team1 = sc.nextLine();

                    System.out.print("Enter Team 2 name: ");
                    String team2 = sc.nextLine();

                    System.out.print("Enter Team 1 score: ");
                    int score1 = sc.nextInt();

                    System.out.print("Enter Team 2 score: ");
                    int score2 = sc.nextInt();

                    matches[count] = new Match(team1, team2, score1, score2);
                    count++;

                    System.out.println("✅ Match result added!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No match data available.");
                        break;
                    }

                    int team1Wins = 0;
                    int team2Wins = 0;
                    int draws = 0;

                    System.out.println("\n--- Match Report ---");

                    for (int i = 0; i < count; i++) {
                        Match m = matches[i];
                        System.out.println(m.team1 + " " + m.score1 + " - " + m.score2 + " " + m.team2);

                        if (m.score1 > m.score2) {
                            team1Wins++;
                        } else if (m.score2 > m.score1) {
                            team2Wins++;
                        } else {
                            draws++;
                        }
                    }

                    System.out.println("\n--- Statistics ---");
                    System.out.println("Total Matches : " + count);
                    System.out.println("Team 1 Wins   : " + team1Wins);
                    System.out.println("Team 2 Wins   : " + team2Wins);
                    System.out.println("Draws         : " + draws);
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
