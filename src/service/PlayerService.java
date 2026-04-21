package service;

import dao.PlayerDAO;
import model.Player;
import java.util.Scanner;

public class PlayerService {

    public static void addPlayer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Position: ");
        String pos = sc.nextLine();

        System.out.print("Goals: ");
        int goals = sc.nextInt();

        System.out.print("Team ID: ");
        int teamId = sc.nextInt();

        Player p = new Player(id, name, age, pos, goals, teamId);
        PlayerDAO.savePlayer(p);
    }

    public static void viewPlayers() {
        for (Player p : PlayerDAO.getAllPlayers()) {
            p.displayPlayer();
        }
    }

    public static void deletePlayer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        PlayerDAO.deletePlayer(id);
    }
}