package model;

public class Stadium {

    private int id;
    private String name;
    private String location;
    private int capacity;
    private boolean available;

    public Stadium() {
    }

    public Stadium(int id, String name, String location, int capacity, boolean available) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.available = available;
    }

    // ✅ GETTERS
    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getCapacity() { return capacity; }
    public boolean isAvailable() { return available; }

    // Display
    public void displayStadium() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Capacity: " + capacity);
        System.out.println("Available: " + available);
        System.out.println("-------------------------");
    }
}