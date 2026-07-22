import java.util.*;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        if (N < 1 || N > 50) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr1 = new int[N];
        for (int i = 0; i < N; i++) {
            arr1[i] = sc.nextInt();
        }

        int M = sc.nextInt();
        if (M < 1 || M > 50) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr2 = new int[M];
        for (int i = 0; i < M; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] merged = new int[N + M];
        int i = 0, j = 0, k = 0;

        while (i < N && j < M) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        
        while (i < N) {
            merged[k++] = arr1[i++];
        }
        while (j < M) {
            merged[k++] = arr2[j++];
        }

        for (int x = 0; x < merged.length; x++) {
            System.out.print(merged[x]);
            if (x < merged.length - 1) System.out.print(" ");
        }
        System.out.println();

        sc.close();
    }
}
