package Football_Management_system.src.main.java.com.example.Football_management.model;

public class Player {
    private String name;
    private int age;
    private String position;

    public Player(String name, int age, String position) {
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public void display() {
        System.out.println("Player: " + name);
        System.out.println("Age: " + age);
        System.out.println("Position: " + position);
    }
}