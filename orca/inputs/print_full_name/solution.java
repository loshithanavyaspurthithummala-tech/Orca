import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read two strings directly
        String firstName = sc.next();
        String lastName = sc.next();
        
        // Print in required format
        System.out.println("Hello " + firstName + " " + lastName + "!");
        
        sc.close();
    }
}
