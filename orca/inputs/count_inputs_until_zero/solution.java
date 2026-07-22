import java.util.*;

public class CountInputsUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int count = 0;

        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("Invalid");
                sc.close();
                return;
            }

            int num = sc.nextInt();

            
            if (num < -1000 || num > 1000) {
                System.out.println("Invalid");
                sc.close();
                return;
            }

            if (num == 0) {
                break; 
            }

            sum += num;
            count++;

            if (count > 100) { 
                System.out.println("Invalid");
                sc.close();
                return;
            }
        }

        System.out.println(sum);
        sc.close();
    }
}
