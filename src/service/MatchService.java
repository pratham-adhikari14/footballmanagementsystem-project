package service;

import dao.MatchDAO;
import model.Match;
import java.time.LocalDate;
import java.util.Scanner;

public class MatchService {

    public static void addMatch() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Team 1: ");
        String t1 = sc.nextLine();

        System.out.print("Team 2: ");
        String t2 = sc.nextLine();

        System.out.print("Score 1: ");
        int s1 = sc.nextInt();

        System.out.print("Score 2: ");
        int s2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Stadium: ");
        String stadium = sc.nextLine();

        Match m = new Match(t1, t2, s1, s2, date, stadium);
        MatchDAO.saveMatch(m);
    }

    public static void viewMatches() {
        for (Match m : MatchDAO.getAllMatches()) {
            m.displayMatch();
        }
    }

    public static void deleteMatch() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Team 1: ");
        String team = sc.nextLine();

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        MatchDAO.deleteMatch(team, date);
    }
}