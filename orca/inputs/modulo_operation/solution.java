import java.util.*;

public class ModuloOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        int A = sc.nextInt();

        
        if (!sc.hasNextInt()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        int B = sc.nextInt();

        if (A < 1 || A > 10000 || B < 1 || B > 10000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int remainder = A % B;

        System.out.println(remainder);

        sc.close();
    }
}
