import java.util.*;

public class DistanceValueBetweenArrays {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2); 
        int count = 0;

        for (int num : arr1) {
            if (isValid(num, arr2, d)) {
                count++;
            }
        }
        return count;
    }

    private boolean isValid(int num, int[] arr2, int d) {
        int left = 0, right = arr2.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (Math.abs(num - arr2[mid]) <= d) {
                return false; 
            }
            if (arr2[mid] < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return true; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arr1Str = sc.nextLine().split(" ");
        int[] arr1 = new int[arr1Str.length];
        for (int i = 0; i < arr1Str.length; i++) {
            arr1[i] = Integer.parseInt(arr1Str[i]);
        }

        String[] arr2Str = sc.nextLine().split(" ");
        int[] arr2 = new int[arr2Str.length];
        for (int i = 0; i < arr2Str.length; i++) {
            arr2[i] = Integer.parseInt(arr2Str[i]);
        }

        int d = Integer.parseInt(sc.nextLine());

        DistanceValueBetweenArrays solver = new DistanceValueBetweenArrays();
        System.out.println(solver.findTheDistanceValue(arr1, arr2, d));
    }
}
