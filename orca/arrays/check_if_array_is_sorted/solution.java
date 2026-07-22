import java.util.*;

public class CheckIfArraySorted {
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

        boolean sorted = true;

      
        for (int i = 0; i < N - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not Sorted");
        }

        sc.close();
    }
}
