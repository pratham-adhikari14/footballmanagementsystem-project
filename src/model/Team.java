package model;

public class Team {

    private String name;
    private int members;

    public Team() {}

    public Team(String name, int members) {
        this.name = name;
        this.members = members;
    }

    // ✅ GETTERS
    public String getName() { return name; }
    public int getMembers() { return members; }

    // ✅ SETTERS
    public void setName(String name) { this.name = name; }
    public void setMembers(int members) { this.members = members; }

    // Display
    public void displayTeam() {
        System.out.println("Team Name: " + name);
        System.out.println("Number of Members: " + members);
        System.out.println("-----------------");
    }
}