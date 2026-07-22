import java.util.*;

public class TriangleValidityCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        if (A < 1 || B < 1 || C < 1 || A > 1000 || B > 1000 || C > 1000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        if (A + B > C && A + C > B && B + C > A) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }

        sc.close();
    }
}
