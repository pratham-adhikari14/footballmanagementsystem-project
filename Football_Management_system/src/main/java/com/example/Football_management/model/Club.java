package Football_Management_system.src.main.java.com.example.Football_management.model;


public class Club {
    private String clubName;
    private String country;

    public Club(String clubName, String country) {
        this.clubName = clubName;
        this.country = country;
    }

    public String getClubName() {
        return clubName;
    }

    public String getCountry() {
        return country;
    }

    public void display() {
        System.out.println("Club Name: " + clubName);
        System.out.println("Country: " + country);
    }
}

