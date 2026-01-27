package Football_Management_system.controller;
import java.util.Scanner;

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
}

public class PlayerController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Player[] players = new Player[5]; // store max 5 players
        int count = 0;

        while (true) {
            System.out.println("\n--- Player Controller Menu ---");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear input buffer

            switch (choice) {

                case 1:
                    if (count >= 5) {
                        System.out.println("❌ Player list is full!");
                        break;
                    }

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter position: ");
                    String position = sc.nextLine();

                    System.out.print("Enter goals: ");
                    int goals = sc.nextInt();

                    players[count] = new Player(name, age, position, goals);
                    count++;

                    System.out.println("✅ Player added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No players to show.");
                    } else {
                        System.out.println("\n--- Player List ---");
                        for (int i = 0; i < count; i++) {
                            players[i].display();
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


            