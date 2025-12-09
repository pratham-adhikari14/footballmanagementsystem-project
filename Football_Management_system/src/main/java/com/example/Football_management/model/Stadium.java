package Football_Management_system.src.main.java.com.example.Football_management.model;

public class Stadium {
    private String stadiumName;
    private int capacity;

    public Stadium(String stadiumName, int capacity) {
        this.stadiumName = stadiumName;
        this.capacity = capacity;
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void display() {
        System.out.println("Stadium: " + stadiumName);
        System.out.println("Capacity: " + capacity);
    }
}