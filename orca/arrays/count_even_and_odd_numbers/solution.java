import java.util.*;

public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N < 1 || N > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int evenCount = 0;
        int oddCount = 0;


        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println(evenCount + " " + oddCount);

        sc.close();
    }
}
