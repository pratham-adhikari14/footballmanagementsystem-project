package Football_Management_system.model;

import java.util.Scanner;

public class Club {
    int id;
    String name;
    String owner;
    int budget;
    String facilities;

    // Default constructor
    public Club() {
    }

    // Parameterized constructor
    public Club(int id, String name, String owner, int budget, String facilities) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.budget = budget;
        this.facilities = facilities;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public int getBudget() { return budget; }
    public void setBudget(int budget) { this.budget = budget; }
    public String getFacilities() { return facilities; }
    public void setFacilities(String facilities) { this.facilities = facilities; }

    // Display method
    public void displayClub() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Owner: " + owner);
        System.out.println("Budget: $" + budget);
        System.out.println("Facilities: " + facilities);
        System.out.println("-------------------------");
    }

    // Input method
    public void inputClubDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Club ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Club Name: ");
        name = sc.nextLine();

        System.out.print("Enter Owner Name: ");
        owner = sc.nextLine();

        System.out.print("Enter Budget: ");
        budget = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Facilities: ");
        facilities = sc.nextLine();
    }

    public static void main(String[] args) {
        Club club = new Club();
        club.inputClubDetails();
        System.out.println("\nClub Details:");
        club.displayClub();
    }
}


