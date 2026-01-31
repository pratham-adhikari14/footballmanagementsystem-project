package Football_Management_system.model;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*; 

public class Player {

    private int playerId;
    private String name;
    private int age;
    private String position;
    private int goals;
    private int teamId;

    static final String FILE_NAME = "players.txt";

    public Player() {}

    public Player(int playerId, String name, int age, String position, int goals, int teamId) {
        this.playerId = playerId;
        this.name = name;
        this.age = age;
        this.position = position;
        this.goals = goals;
        this.teamId = teamId;
    }

    public void inputPlayer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Player ID: ");
        this.playerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Player Name: ");
        this.name = sc.nextLine();

        System.out.print("Enter Player Age: ");
        this.age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Player Position: ");
        this.position = sc.nextLine();

        System.out.print("Enter Goals Scored: ");
        this.goals = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Team ID: ");
        this.teamId = sc.nextInt();
        sc.nextLine();

        System.out.println("✅ Player details added successfully!");
    }

    public void displayPlayer() {
        System.out.println("\nPlayer ID : " + playerId);
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Position  : " + position);
        System.out.println("Goals     : " + goals);
        System.out.println("Team ID   : " + teamId);
        System.out.println("-----------------------------");
    }

  
    public String toFileString() {
        return playerId + "," + name + "," + age + "," + position + "," + goals + "," + teamId;
    }

   
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Player saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving player to file.");
        }
    }

   
    public static void readFromFile(ArrayList<Player> players) {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No player data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Player p = new Player(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Integer.parseInt(data[4]),
                        Integer.parseInt(data[5])
                );
                players.add(p);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Error reading player data.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Player> players = new ArrayList<>();

       
        readFromFile(players);

        int choice;

        do {
            System.out.println("\n--- FOOTBALL PLAYER MANAGEMENT ---");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Player player = new Player();
                    player.inputPlayer();
                    player.saveToFile();  // Save to file
                    players.add(player);
                    break;

                case 2:
                    if (players.isEmpty()) {
                        System.out.println("No players available.");
                    } else {
                        System.out.println("\n--- PLAYER LIST ---");
                        for (Player p : players) {
                            p.displayPlayer();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);
    }
}
