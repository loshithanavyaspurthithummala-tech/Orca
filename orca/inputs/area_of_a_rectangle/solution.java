import java.util.*;

public class AreaOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        int L = sc.nextInt();

        if (!sc.hasNextInt()) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        int W = sc.nextInt();

        if (L < 1 || L > 1000 || W < 1 || W > 1000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int area = L * W;

        System.out.println(area);

        sc.close();
    }
}
