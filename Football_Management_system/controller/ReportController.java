package Football_Management_system.controller;

import java.util.Scanner;
import java.io.*;  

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

 
    String toFileString() {
        return team1 + "," + team2 + "," + score1 + "," + score2;
    }
}

public class ReportController {

    static final String FILE_NAME = "reports.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Report Controller Menu ---");
            System.out.println("1. Add Match Result");
            System.out.println("2. View Match Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {
                        sc.nextLine();
                        System.out.print("Enter Team 1 name: ");
                        String team1 = sc.nextLine();

                        System.out.print("Enter Team 2 name: ");
                        String team2 = sc.nextLine();

                        System.out.print("Enter Team 1 score: ");
                        int score1 = sc.nextInt();

                        System.out.print("Enter Team 2 score: ");
                        int score2 = sc.nextInt();

                        Match match = new Match(team1, team2, score1, score2);

                        FileWriter fw = new FileWriter(FILE_NAME, true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write(match.toFileString());
                        bw.newLine();
                        bw.close();

                        System.out.println("✅ Match result saved to file!");

                    } catch (IOException e) {
                        System.out.println("❌ Error writing to file.");
                    }
                    break;

                case 2:
                    try {
                        File file = new File(FILE_NAME);

                        if (!file.exists()) {
                            System.out.println("No match data available.");
                            break;
                        }

                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;

                        int count = 0;
                        int team1Wins = 0;
                        int team2Wins = 0;
                        int draws = 0;

                        System.out.println("\n--- Match Report ---");

                        while ((line = br.readLine()) != null) {
                            String[] data = line.split(",");

                            Match m = new Match(
                                    data[0],
                                    data[1],
                                    Integer.parseInt(data[2]),
                                    Integer.parseInt(data[3])
                            );

                            System.out.println(m.team1 + " " + m.score1 + " - " + m.score2 + " " + m.team2);

                            if (m.score1 > m.score2) {
                                team1Wins++;
                            } else if (m.score2 > m.score1) {
                                team2Wins++;
                            } else {
                                draws++;
                            }

                            count++;
                        }

                        br.close();

                        System.out.println("\n--- Statistics ---");
                        System.out.println("Total Matches : " + count);
                        System.out.println("Team 1 Wins   : " + team1Wins);
                        System.out.println("Team 2 Wins   : " + team2Wins);
                        System.out.println("Draws         : " + draws);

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
