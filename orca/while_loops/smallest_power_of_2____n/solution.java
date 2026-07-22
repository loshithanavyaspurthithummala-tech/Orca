import java.util.Scanner;

public class SmallestPowerOfTwo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            long N = sc.nextLong(); // N can be up to 10^9

            // Validate constraints
            if (N < 1 || N > 1_000_000_000L) {
                System.out.println("Error: N must be between 1 and 10^9.");
                return;
            }

            long power = 1; // Start from 2^0 = 1

            // Keep multiplying by 2 until power >= N
            while (power < N) {
                power *= 2;
            }

            System.out.println(power);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a positive integer.");
        } finally {
            sc.close();
        }
    }
}
