package model;

public class Coach {

    private int id;
    private String name;
    private int age;
    private String contact;
    private String teamAssigned;
    private String experience;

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

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getContact() {
        return contact;
    }

    public String getTeamAssigned() {
        return teamAssigned;
    }

    public String getExperience() {
        return experience;
    }

    // Display method
    public void displayCoach() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Contact: " + contact);
        System.out.println("Team Assigned: " + teamAssigned);
        System.out.println("Experience: " + experience);
        System.out.println("--------------------------");
    }
}