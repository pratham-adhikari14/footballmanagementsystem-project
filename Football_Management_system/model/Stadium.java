package Football_Management_system.model;

import java.util.Scanner;

public class Stadium {
    int id;
    String name;
    String location;
    int capacity;
    boolean available;

   
    public Stadium() {
    }

    public Stadium(int id, String name, String location, int capacity, boolean available) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.available = available;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

   
    public void displayStadium() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Capacity: " + capacity);
        System.out.println("Available: " + available);
        System.out.println("-------------------------");
    }

    
    public void inputStadiumDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Stadium ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Stadium Name: ");
        name = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();

        System.out.print("Enter Capacity: ");
        capacity = sc.nextInt();
        sc.nextLine();

        System.out.print("Is Stadium Available? (true/false): ");
        available = sc.nextBoolean();
    }

    public static void main(String[] args) {
        Stadium stadium = new Stadium();
        stadium.inputStadiumDetails();
        System.out.println("\nStadium Details:");
        stadium.displayStadium();
    }
}
