package service;

import dao.TeamDAO;
import model.Team;
import java.util.Scanner;

public class TeamService {

    public static void addTeam() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Members: ");
        int members = sc.nextInt();

        Team t = new Team(name, members);
        TeamDAO.saveTeam(t);
    }

    public static void viewTeams() {
        for (Team t : TeamDAO.getAllTeams()) {
            t.displayTeam();
        }
    }

    public static void deleteTeam() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        TeamDAO.deleteTeam(name);
    }
}