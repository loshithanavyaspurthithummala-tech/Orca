import java.util.*;

public class MoveZeroesSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = Arrays.stream(sc.nextLine().trim().split("\\s+"))
                           .mapToInt(Integer::parseInt).toArray();


        List<Integer> nonZero = new ArrayList<>();
        for (int num : nums) {
            if (num != 0) {
                nonZero.add(num);
            }
        }

        Collections.sort(nonZero);


        int idx = 0;
        for (int val : nonZero) {
            nums[idx++] = val;
        }
        while (idx < nums.length) {
            nums[idx++] = 0;
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + (i < nums.length - 1 ? " " : ""));
        }
        sc.close();
    }
}
