import java.util.*;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        if (N < 1 || N > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr1 = new int[N];
        for (int i = 0; i < N; i++) {
            arr1[i] = sc.nextInt();
            if (arr1[i] < -1000 || arr1[i] > 1000) {
                System.out.println("Invalid");
                sc.close();
                return;
            }
        }

        int M = sc.nextInt();
        if (M < 1 || M > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr2 = new int[M];
        for (int i = 0; i < M; i++) {
            arr2[i] = sc.nextInt();
            if (arr2[i] < -1000 || arr2[i] > 1000) {
                System.out.println("Invalid");
                sc.close();
                return;
            }
        }

        Set<Integer> set1 = new HashSet<>();
        for (int num : arr1) {
            set1.add(num);
        }

        Set<Integer> intersection = new HashSet<>();
        for (int num : arr2) {
            if (set1.contains(num)) {
                intersection.add(num);
            }
        }

        if (intersection.isEmpty()) {
            System.out.println("None");
        } else {
            List<Integer> resultList = new ArrayList<>(intersection);
            Collections.sort(resultList);

            for (int i = 0; i < resultList.size(); i++) {
                System.out.print(resultList.get(i));
                if (i < resultList.size() - 1) System.out.print(" ");
            }
            System.out.println();
        }

        sc.close();
    }
}
