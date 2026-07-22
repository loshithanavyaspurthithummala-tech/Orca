import java.util.Scanner;

public class MaxDigitFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        // Input validation
        if (!sc.hasNextLong()) {
            sc.close();
            return;
        }

        long N = sc.nextLong();
        if (N < 1 || N > 1_000_000_000L) {
            sc.close();
            return;
        }

        int maxDigit = 0;
        long temp = N;

        // While loop to find maximum digit
        while (temp > 0) {
            int digit = (int)(temp % 10);
            if (digit > maxDigit) {
                maxDigit = digit;
                if (maxDigit == 9) break; // Optimization: 9 is the highest possible digit
            }
            temp /= 10;
        }

        System.out.println( maxDigit);
        sc.close();
    }
}
