import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            return;
        }

        long n = sc.nextLong();
        if (n < 1 || n > 1_000_000_000L) {
            return;
        }

        while (n >= 10) { 
            long sum = 0;
            while (n > 0) {
                sum += n % 10; 
                n /= 10;      
            }
            n = sum; 
        }

        System.out.println(n);
    }
}
