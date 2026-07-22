import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Validate input
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            return;
        }

        int N = sc.nextInt();

        // Check even or odd
        if (N % 2 == 0) {
            System.out.println("Even");
        } else if (N % 2 != 0) { // Fixed operator
            System.out.println("Odd");
        }

        sc.close();
    }
}

