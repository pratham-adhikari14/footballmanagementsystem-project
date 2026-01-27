package Football_Management_system.model;

import java.util.Scanner;

public class Coach {
    int id;            
    String name;        
    int age;           
    String contact;    
    String teamAssigned; 
    String experience; 

    // Default constructor
    public Coach() {
    }

    // Parameterized constructor
    public Coach(int id, String name, int age, String contact, String teamAssigned, String experience) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.teamAssigned = teamAssigned;
        this.experience = experience;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getTeamAssigned() { return teamAssigned; }
    public void setTeamAssigned(String teamAssigned) { this.teamAssigned = teamAssigned; }
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    // Simple method to print coach details
    public void displayCoach() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Contact: " + contact);
        System.out.println("Team Assigned: " + teamAssigned);
        System.out.println("Experience: " + experience);
        System.out.println("--------------------------");
    }

    // Method to take user input and create a coach
    public void inputCoachDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Coach ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Coach Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Contact: ");
        contact = sc.nextLine();

        System.out.print("Enter Team Assigned: ");
        teamAssigned = sc.nextLine();

        System.out.print("Enter Experience: ");
        experience = sc.nextLine();
    }

    // Main method to test input and display
    public static void main(String[] args) {
        Coach coach = new Coach();
        coach.inputCoachDetails();  // take input from user
        System.out.println("\nCoach Details:");
        coach.displayCoach();       // display entered details
    }
}
