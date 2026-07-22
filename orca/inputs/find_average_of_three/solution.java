import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        if (x < -1000 || x > 1000 || y < -1000 || y > 1000 || z < -1000 || z > 1000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        double avg = (x + y + z) / 3.0;

        System.out.printf("%.2f%n", avg);

        sc.close();
    }
}
