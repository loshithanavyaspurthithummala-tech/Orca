import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();

        if (A < 1 || B < 1 || A > 1_000_000 || B > 1_000_000) {
            System.out.println("Input values out of constraints.");
            sc.close();
            return;
        }

        int gcd = 1; 
        int min = (A < B) ? A : B;

        for (int i = 1; i <= min; i++) {
            if (A % i == 0 && B % i == 0) {
                gcd = i; 
            }
        }

        System.out.println(gcd);
        sc.close();
    }
}
