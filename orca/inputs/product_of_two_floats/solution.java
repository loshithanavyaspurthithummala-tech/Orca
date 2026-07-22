import java.util.*;

public class ProductOfTwoFloats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        double x = sc.nextDouble();

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        double y = sc.nextDouble();

        if (x < -100.0 || x > 100.0 || y < -100.0 || y > 100.0) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        double product = x * y;

        System.out.printf("%.2f%n", product);

        sc.close();
    }
}
