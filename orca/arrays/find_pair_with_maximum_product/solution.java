
import java.util.*;

public class MaxProductPair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N < 2 || N > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < -10000 || arr[i] > 10000) {
                System.out.println("Invalid");
                sc.close();
                return;
            }
        }

        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }

            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        long product1 = (long) max1 * max2;
        long product2 = (long) min1 * min2;

        long maxProduct = Math.max(product1, product2);

        System.out.println(maxProduct);

        sc.close();
    }
}
