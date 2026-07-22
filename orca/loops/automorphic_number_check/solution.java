import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        if (N < 1 || N > 10000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int square = N * N;
        int temp = N;
        boolean isAutomorphic = true;

        while (temp > 0) {
            if (temp % 10 != square % 10) {
                isAutomorphic = false;
                break;
            }
            temp /= 10;
            square /= 10;
        }

        if (isAutomorphic) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }

        sc.close();
    }
}
