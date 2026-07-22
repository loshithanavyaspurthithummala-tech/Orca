import java.util.Scanner;

public class RemoveTrailingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            sc.close();
            return;
        }

        long n = sc.nextLong();

        if (n < 1 || n > 1_000_000_000L) {
            sc.close();
            return;
        }

        while (n % 10 == 0) {
            n /= 10; 
        }

        System.out.println(n);
        sc.close();
    }
}
