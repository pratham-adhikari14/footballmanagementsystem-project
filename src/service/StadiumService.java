package service;

import dao.StadiumDAO;
import model.Stadium;
import java.util.Scanner;

public class StadiumService {

    public static void addStadium() {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Location: ");
        String loc = sc.nextLine();

        System.out.print("Capacity: ");
        int cap = sc.nextInt();

        System.out.print("Available (true/false): ");
        boolean avail = sc.nextBoolean();

        Stadium s = new Stadium(id, name, loc, cap, avail);
        StadiumDAO.saveStadium(s);
    }

    public static void viewStadiums() {
        for (Stadium s : StadiumDAO.getAllStadiums()) {
            s.displayStadium();
        }
    }

    public static void deleteStadium() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        StadiumDAO.deleteStadium(id);
    }
}