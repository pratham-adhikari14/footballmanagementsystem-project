package model;

public class Player {

    private int playerId;
    private String name;
    private int age;
    private String position;
    private int goals;
    private int teamId;

    public Player() {}

    public Player(int playerId, String name, int age, String position, int goals, int teamId) {
        this.playerId = playerId;
        this.name = name;
        this.age = age;
        this.position = position;
        this.goals = goals;
        this.teamId = teamId;
    }

    // ✅ GETTERS (IMPORTANT)
    public int getPlayerId() { return playerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPosition() { return position; }
    public int getGoals() { return goals; }
    public int getTeamId() { return teamId; }

    // Display
    public void displayPlayer() {
        System.out.println("\nPlayer ID : " + playerId);
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Position  : " + position);
        System.out.println("Goals     : " + goals);
        System.out.println("Team ID   : " + teamId);
        System.out.println("-----------------------------");
    }
}