import java.util.Scanner;

public class LCMCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int a = sc.nextInt();

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int b = sc.nextInt();

        // Validate range
        if (a < 1 || a > 10000 || b < 1 || b > 10000) {
            sc.close();
            return;
        }

        int lcm = Math.max(a, b);

        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                System.out.println(lcm);
                break;
            }
            lcm++;
        }

        sc.close();
    }
}
