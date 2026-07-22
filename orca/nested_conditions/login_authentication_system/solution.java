import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username = sc.nextLine();

        if (username.equals("guest")) {
            System.out.println("Guest Access Granted");
        } 
        else if (username.equals("admin")) {
            String password = sc.nextLine();

            if (password.equals("secret123")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Incorrect Password");
            }
        } 
        else {
            System.out.println("User Not Found");
        }

        sc.close();
    }
}