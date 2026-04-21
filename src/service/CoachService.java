package service;

import dao.CoachDAO;
import model.Coach;
import java.util.Scanner;

public class CoachService {

    public static void addCoach() {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        System.out.print("Team: ");
        String team = sc.nextLine();

        System.out.print("Experience: ");
        String exp = sc.nextLine();

        Coach coach = new Coach(id, name, age, contact, team, exp);
        CoachDAO.saveCoach(coach);
    }

    public static void viewCoaches() {
        for (Coach c : CoachDAO.getAllCoaches()) {
            c.displayCoach();
        }
    }

    public static void deleteCoach() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        CoachDAO.deleteCoach(id);
    }
}