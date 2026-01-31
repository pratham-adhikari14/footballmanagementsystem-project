package Football_Management_system.controller;

import java.util.Scanner;
import java.io.*;   

class Player {
    String name;
    int age;
    String position;
    int goals;

    Player(String name, int age, String position, int goals) {
        this.name = name;
        this.age = age;
        this.position = position;
        this.goals = goals;
    }

    void display() {
        System.out.println("Name     : " + name);
        System.out.println("Age      : " + age);
        System.out.println("Position : " + position);
        System.out.println("Goals    : " + goals);
        System.out.println("-------------------------");
    }

    
    String toFileString() {
        return name + "," + age + "," + position + "," + goals;
    }
}

public class PlayerController {

    static final String FILE_NAME = "players.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Player Controller Menu ---");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter position: ");
                        String position = sc.nextLine();

                        System.out.print("Enter goals: ");
                        int goals = sc.nextInt();

                        Player player = new Player(name, age, position, goals);

                        // 🔹 Write player to file
                        FileWriter fw = new FileWriter(FILE_NAME, true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        bw.write(player.toFileString());
                        bw.newLine();
                        bw.close();

                        System.out.println("✅ Player saved to file successfully!");

                    } catch (IOException e) {
                        System.out.println("❌ Error writing to file.");
                    }
                    break;

                case 2:
                    try {
                        File file = new File(FILE_NAME);

                        if (!file.exists()) {
                            System.out.println("No players to show.");
                            break;
                        }

                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;

                        System.out.println("\n--- Player List ---");

                        while ((line = br.readLine()) != null) {
                            String[] data = line.split(",");

                            Player player = new Player(
                                    data[0],
                                    Integer.parseInt(data[1]),
                                    data[2],
                                    Integer.parseInt(data[3])
                            );

                            player.display();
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
