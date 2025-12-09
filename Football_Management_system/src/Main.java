package Football_Management_system.src;


import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n==== Football Management System ====");
        System.out.println("1. Player Management");
        System.out.println("2. Team Management");
        System.out.println("3. Match Management");
        System.out.println("4. Manager Management");
        System.out.println("5. Stadium Management");
        System.out.println("6. Club Management");
        System.out.println("7. Win/Loss statistics");
        System.out.println("8. Exit");

        System.out.print("Enter choice: ");
        int num = sc.nextInt();
        sc.nextLine(); 

        
        if (num == 1) {
            System.out.println("1. Player Management");
            System.out.print("Please enter the player name: ");
            String playerName = sc.nextLine();
            System.out.println("player " + playerName + " added successfully!");

        }

    else if(num==2){
          System.out.println("2. Team Management");
            System.out.print("Please enter the team name: ");
            String teamName = sc.nextLine();
            System.out.println("team" + teamName + " added successfully!");

    }


      else if(num==3){
          System.out.println("3. Match Management");
            System.out.print("Which match do you want to manage:"); 
            String matchManagement = sc.nextLine();
        System.out.println("match" + matchManagement + " manage successfully! ");

    }


    
    else if(num==4){
          System.out.println("4. Manager Managemrnt");
           System.out.print("enter the name of coach with club:"); 
            String managerName = sc.nextLine();
        System.out.println("coach name" + managerName + " manage successfully!");

    }

    else if(num==5){
          System.out.println("5. Stadium Management");
          System.out.print("enter the stadium name and address"); 
            String stadiumName = sc.nextLine();
        System.out.println("stadium name" + stadiumName + " manage successfully!");

    }

    else if(num==6){
          System.out.println("6. Club Management");
          System.out.print("enter the club name"); 
            String clubName = sc.nextLine();
        System.out.println("club name" + clubName + " manage successfully!");

    }

   
     else if(num==7){
          System.out.println("7. Win/Loss statistics");
          System.out.print("enter the club name who win the match");
          String winclubNmae = sc.nextLine();
          System.out.println("club name" + winclubNmae + "win");
          

    }


    
     else if(num==8){
          System.out.println("8. Exit");
           System.out.print("do you want to exit");
           
           
          

    }


        sc.close();
    }
}


