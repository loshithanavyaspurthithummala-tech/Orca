import java.util.Scanner;

public class OppositeBoolean {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input and normalize (trim spaces, lowercase)
        String input = scanner.nextLine().trim().toLowerCase();

        // Check and print opposite boolean
        if (input.equals("true")) {
            System.out.println("false");
        } else if (input.equals("false")) {
            System.out.println("true");
        } else {
            System.out.println("Invalid input. Please enter 'true' or 'false' in lowercase.");
        }

        scanner.close();
    }
}
