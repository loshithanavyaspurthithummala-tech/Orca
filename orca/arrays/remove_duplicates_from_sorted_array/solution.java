import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N < 1 || N > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print(arr[0]);

        for (int i = 1; i < N; i++) {
            if (arr[i] != arr[i - 1]) {
                System.out.print(" " + arr[i]);
            }
        }
        System.out.println();

        sc.close();
    }
}
