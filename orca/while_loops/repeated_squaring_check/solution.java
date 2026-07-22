import java.util.Scanner;

public class RepeatedSquaringCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            sc.close();
            return;
        }
        long N = sc.nextLong();

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int B = sc.nextInt();

    
        if (N < 1 || N > 1_000_000_000L || B < 2 || B > 10) {
            sc.close();
            return;
        }

        if (N == 1) {
            System.out.println("Yes");
            sc.close();
            return;
        }

        long value = 1;
        boolean isPerfectPower = false;

        while (value < N) {
            value *= B;
            if (value == N) {
                isPerfectPower = true;
                break;
            }
        }

        System.out.println(isPerfectPower ? "Yes" : "No");
        sc.close();
    }
}
