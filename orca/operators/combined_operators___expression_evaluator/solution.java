import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        // Constraints check (optional for safety)
        if (A < -100 || A > 100 || B < -100 || B > 100 || C < 1 || C > 100) {
            System.out.println("Input values out of constraints.");
            sc.close();
            return;
        }

        int result = (A + B) * C - (A % C);

        System.out.println(result);

        sc.close();
    }
}
