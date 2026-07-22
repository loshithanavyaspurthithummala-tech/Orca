import java.util.*;

public class SymmetricSkyline {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().split(" ");
        int n = parts.length;
        long[] heights = new long[n];

        for (int i = 0; i < n; i++) {
            heights[i] = Long.parseLong(parts[i]);
        }

        int l = 0, r = n - 1;
        boolean symmetric = true;

        while (l < r) {
            if (Math.abs(heights[l] - heights[r]) > 1) {
                symmetric = false;
                break;
            }
            l++;
            r--;
        }

        System.out.println(symmetric);
        sc.close();
    }
}
