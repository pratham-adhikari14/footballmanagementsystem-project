package model;

public class Club {
    private int id;
    private String name;
    private String owner;
    private int budget;
    private String facilities;

    public Club() {}

    public Club(int id, String name, String owner, int budget, String facilities) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.budget = budget;
        this.facilities = facilities;
    }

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

    public void displayClub() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Owner: " + owner);
        System.out.println("Budget: " + budget);
        System.out.println("Facilities: " + facilities);
        System.out.println("----------------------");
    }
}