import java.util.*;

public class SpaceFleetSync {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long[] fleet1 = Arrays.stream(sc.nextLine().split(" "))
                              .mapToLong(Long::parseLong).toArray();
        long[] fleet2 = Arrays.stream(sc.nextLine().split(" "))
                              .mapToLong(Long::parseLong).toArray();
        long target = Long.parseLong(sc.nextLine());

        int i = 0, j = fleet2.length - 1;
        boolean found = false;

        while (i < fleet1.length && j >= 0) {
            long sum = fleet1[i] + fleet2[j];
            if (sum == target) {
                found = true;
                break;
            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }

        System.out.println(found);
        sc.close();
    }
}
