import java.util.Scanner;

public class DisplayInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your address: ");
        String address = sc.nextLine();

        System.out.print("Enter your class: ");
        String cls = sc.nextLine();
 
       System.out.println("\n--- Your Information ---");
        System.out.println("Name   : " + name);
        System.out.println("Address: " + address);
        System.out.println("Class  : " + cls);

        sc.close();
    }
}
