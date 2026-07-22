import java.util.*;

public class CheckIfNAndDoubleExist {
    public boolean checkIfExist(int[] arr) {
        Arrays.sort(arr); 

        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] * 2;
            if (binarySearch(arr, target, i)) {
                return true;
            }
        }
        return false;
    }

    private boolean binarySearch(int[] arr, int target, int excludeIndex) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target && mid != excludeIndex) {
                return true;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arrStr = sc.nextLine().split(" ");
        int[] arr = new int[arrStr.length];
        for (int i = 0; i < arrStr.length; i++) {
            arr[i] = Integer.parseInt(arrStr[i]);
        }

        CheckIfNAndDoubleExist solver = new CheckIfNAndDoubleExist();
        System.out.println(solver.checkIfExist(arr));
    }
}
