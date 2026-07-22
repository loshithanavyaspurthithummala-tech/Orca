import java.util.Scanner;

public class CollatzSequenceLength {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            long N = sc.nextLong(); // Use long to avoid overflow during 3*N+1

            // Validate constraints
            if (N < 1 || N > 1_000_000L) {
                System.out.println("Error: N must be between 1 and 10^6.");
                return;
            }

            int steps = 0;
            long current = N;

            // Apply Collatz rules until we reach 1
            while (current != 1) {
                if (current % 2 == 0) {
                    current /= 2; // Even
                } else {
                    current = current * 3 + 1; // Odd
                }
                steps++;
            }

            System.out.println(steps);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a positive integer.");
        } finally {
            sc.close();
        }
    }
}
