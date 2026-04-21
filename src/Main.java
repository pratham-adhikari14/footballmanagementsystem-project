import service.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.println("\n==== Football Management System ====");
            System.out.println("1. Player Management");
            System.out.println("2. Team Management");
            System.out.println("3. Match Management");
            System.out.println("4. Coach Management");
            System.out.println("5. Stadium Management");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            num = sc.nextInt();

            switch (num) {

                case 1:
                    playerMenu();
                    break;

                case 2:
                    teamMenu();
                    break;

                case 3:
                    matchMenu();
                    break;

                case 4:
                    coachMenu();
                    break;

                case 5:
                    stadiumMenu();
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (num != 6);

        sc.close();
    }

    // ================= PLAYER MENU =================
    public static void playerMenu() {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Player Management ---");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Delete Player");
            System.out.println("0. Back");

            ch = sc.nextInt();

            switch (ch) {
                case 1: PlayerService.addPlayer(); break;
                case 2: PlayerService.viewPlayers(); break;
                case 3: PlayerService.deletePlayer(); break;
            }

        } while (ch != 0);
    }

    // ================= TEAM MENU =================
    public static void teamMenu() {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Team Management ---");
            System.out.println("1. Add Team");
            System.out.println("2. View Teams");
            System.out.println("3. Delete Team");
            System.out.println("0. Back");

            ch = sc.nextInt();

            switch (ch) {
                case 1: TeamService.addTeam(); break;
                case 2: TeamService.viewTeams(); break;
                case 3: TeamService.deleteTeam(); break;
            }

        } while (ch != 0);
    }

    // ================= MATCH MENU =================
    public static void matchMenu() {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Match Management ---");
            System.out.println("1. Add Match");
            System.out.println("2. View Matches");
            System.out.println("3. Delete Match");
            System.out.println("0. Back");

            ch = sc.nextInt();

            switch (ch) {
                case 1: MatchService.addMatch(); break;
                case 2: MatchService.viewMatches(); break;
                case 3: MatchService.deleteMatch(); break;
            }

        } while (ch != 0);
    }

    // ================= COACH MENU =================
    public static void coachMenu() {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Coach Management ---");
            System.out.println("1. Add Coach");
            System.out.println("2. View Coaches");
            System.out.println("3. Delete Coach");
            System.out.println("0. Back");

            ch = sc.nextInt();

            switch (ch) {
                case 1: CoachService.addCoach(); break;
                case 2: CoachService.viewCoaches(); break;
                case 3: CoachService.deleteCoach(); break;
            }

        } while (ch != 0);
    }

    // ================= STADIUM MENU =================
    public static void stadiumMenu() {
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Stadium Management ---");
            System.out.println("1. Add Stadium");
            System.out.println("2. View Stadiums");
            System.out.println("3. Delete Stadium");
            System.out.println("0. Back");

            ch = sc.nextInt();

            switch (ch) {
                case 1: StadiumService.addStadium(); break;
                case 2: StadiumService.viewStadiums(); break;
                case 3: StadiumService.deleteStadium(); break;
            }

        } while (ch != 0);
    }
}