import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    
    public static void saveToFile(String fileName, String data) {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write(data + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;

        do {

            System.out.println("\n==== Football Management System ====");
            System.out.println("1. Player Management");
            System.out.println("2. Team Management");
            System.out.println("3. Match Management");
            System.out.println("4. Manager Management");
            System.out.println("5. Stadium Management");
            System.out.println("6. Club Management");
            System.out.println("7. Win/Loss Statistics");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            num = sc.nextInt();
            sc.nextLine();

            switch (num) {

                case 1:
                    System.out.println("\n--- Player Management ---");
                    System.out.print("Enter player name: ");
                    String playerName = sc.nextLine();

                    saveToFile("players.txt", playerName);

                    System.out.println("Player " + playerName + " added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Team Management ---");
                    System.out.print("Enter team name: ");
                    String teamName = sc.nextLine();

                    saveToFile("teams.txt", teamName);

                    System.out.println("Team " + teamName + " added successfully!");
                    break;

                case 3:
                    System.out.println("\n--- Match Management ---");
                    System.out.print("Enter match details: ");
                    String matchName = sc.nextLine();

                    saveToFile("matches.txt", matchName);

                    System.out.println("Match " + matchName + " scheduled successfully!");
                    break;

                case 4:
                    System.out.println("\n--- Manager Management ---");
                    System.out.print("Enter coach name: ");
                    String managerName = sc.nextLine();

                    saveToFile("coaches.txt", managerName);

                    System.out.println("Coach " + managerName + " added successfully!");
                    break;

                case 5:
                    System.out.println("\n--- Stadium Management ---");
                    System.out.print("Enter stadium name: ");
                    String stadiumName = sc.nextLine();

                    saveToFile("stadiums.txt", stadiumName);

                    System.out.println("Stadium " + stadiumName + " added successfully!");
                    break;

                case 6:
                    System.out.println("\n--- Club Management ---");
                    System.out.print("Enter club name: ");
                    String clubName = sc.nextLine();

                    saveToFile("clubs.txt", clubName);

                    System.out.println("Club " + clubName + " added successfully!");
                    break;

                case 7:
                    System.out.println("\n--- Win/Loss Statistics ---");
                    System.out.print("Enter winning club: ");
                    String winClubName = sc.nextLine();

                    saveToFile("statistics.txt", winClubName + " won the match");

                    System.out.println("Statistics saved successfully!");
                    break;

                case 8:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (num != 8);

        sc.close();
    }
}

