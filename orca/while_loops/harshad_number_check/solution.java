import java.util.Scanner;

public class HarshadNumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            sc.close();
            return;
        }

        long N = sc.nextLong();

        if (N < 1 || N > 1_000_000_000L) {
            sc.close();
            return;
        }

        long temp = N;
        long digitSum = 0;

        while (temp > 0) {
            digitSum += temp % 10; 
            temp /= 10;            
        }

        if (N % digitSum == 0) {
            System.out.println("Harshad");
        } else {
            System.out.println("Not Harshad");
        }

        sc.close();
    }
}
