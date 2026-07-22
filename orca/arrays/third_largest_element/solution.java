import java.util.*;

public class ThirdLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        // Validate constraints
        if (N < 1 || N > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

      
        TreeSet<Integer> set = new TreeSet<>(Collections.reverseOrder());
        for (int num : arr) {
            set.add(num);
        }

        
        if (set.size() < 3) {
            System.out.println(-1);
        } else {
            
            Iterator<Integer> it = set.iterator();
            it.next();
            it.next(); 
            System.out.println(it.next()); 
        }

        sc.close();
    }
}
