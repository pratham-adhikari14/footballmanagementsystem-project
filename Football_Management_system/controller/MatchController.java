package Football_Management_system.controller;

import java.util.Scanner;
import java.io.*;   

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

   
    String toFileString() {
        return team1 + "," + team2 + "," + score1 + "," + score2 + "," + date;
    }
}

public class MatchController {

    static final String FILE_NAME = "matches.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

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
                    try {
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

                        Match match = new Match(team1, team2, score1, score2, date);

                       
                        FileWriter fw = new FileWriter(FILE_NAME, true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write(match.toFileString());
                        bw.newLine();
                        bw.close();

                        System.out.println("✅ Match saved to file successfully!");

                    } catch (IOException e) {
                        System.out.println("❌ Error writing to file.");
                    }
                    break;

                case 2:
                    try {
                        File file = new File(FILE_NAME);

                        if (!file.exists()) {
                            System.out.println("No matches available.");
                            break;
                        }

                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;

                        System.out.println("\n--- Match Results ---");

                        while ((line = br.readLine()) != null) {
                            String[] data = line.split(",");

                            Match match = new Match(
                                    data[0],
                                    data[1],
                                    Integer.parseInt(data[2]),
                                    Integer.parseInt(data[3]),
                                    data[4]
                            );

                            match.display();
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
