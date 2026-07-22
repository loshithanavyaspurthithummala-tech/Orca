import java.util.*;

public class LCMUsingLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

       
        if (A < 1 || B < 1 || A > 1000 || B > 1000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int lcm = Math.max(A, B);

        while (true) {
            if (lcm % A == 0 && lcm % B == 0) {
                System.out.println(lcm);
                break;
            }
            lcm++;
        }

        sc.close();
    }
}
