import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read the number of elements
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. First value must be an integer.");
                return;
            }
            int N = scanner.nextInt();

            if (N < 0) {
                System.out.println("Number of elements cannot be negative.");
                return;
            }

            int sum = 0;

            // Read N integers and calculate sum
            for (int i = 0; i < N; i++) {
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Expected an integer at position " + (i + 1));
                    return;
                }
                sum += scanner.nextInt();
            }

            // Output the sum
            System.out.println(sum);

        } finally {
            scanner.close();
        }
    }
}
