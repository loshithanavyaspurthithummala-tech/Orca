import java.util.Scanner;

public class DivideByTwoCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            System.out.println("Invalid input. Please enter a positive integer.");
            return;
        }

        long n = sc.nextLong();
        if (n < 1 || n > 1_000_000_000L) {
            return;
        }

        int count = 0;
        while (n > 0) {
            n /= 2;  
            count++;
        }

        System.out.println(count);
    }
}
