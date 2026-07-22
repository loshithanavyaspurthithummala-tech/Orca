import java.util.Scanner;

public class FactorialRecursion {

    // Recursive method to compute factorial
    public static long factorial(int n) {
        // Base case
        if (n == 0 || n == 1) {
            return 1;
        }
        // Recursive case
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int n = sc.nextInt();

            // Validate constraints
            if (n < 0 || n > 20) {
                return;
            }

            long result = factorial(n);

            System.out.println(result);

        } catch (Exception e) {
        } finally {
            sc.close();
        }
    }
}
