package Football_Management_system.model;

import java.util.Scanner;
import java.io.*;  

public class Coach {
    int id;
    String name;
    int age;
    String contact;
    String teamAssigned;
    String experience;

    static final String FILE_NAME = "coaches.txt";

    public Coach() {
    }

    public Coach(int id, String name, int age, String contact, String teamAssigned, String experience) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.teamAssigned = teamAssigned;
        this.experience = experience;
    }

    public void displayCoach() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Contact: " + contact);
        System.out.println("Team Assigned: " + teamAssigned);
        System.out.println("Experience: " + experience);
        System.out.println("--------------------------");
    }

    public void inputCoachDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Coach ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Coach Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Contact: ");
        contact = sc.nextLine();

        System.out.print("Enter Team Assigned: ");
        teamAssigned = sc.nextLine();

        System.out.print("Enter Experience: ");
        experience = sc.nextLine();
    }

   
    public String toFileString() {
        return id + "," + name + "," + age + "," + contact + "," + teamAssigned + "," + experience;
    }

   
    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Coach data saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving coach data.");
        }
    }


    public static void readFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No coach data available.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- Coach List ---");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Coach c = new Coach(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        data[4],
                        data[5]
                );

                c.displayCoach();
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error reading coach data.");
        }
    }

    public static void main(String[] args) {
        Coach coach = new Coach();
        coach.inputCoachDetails();
        coach.saveToFile();      
        readFromFile();          
    }
}
