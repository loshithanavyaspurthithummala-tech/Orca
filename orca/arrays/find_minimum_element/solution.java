import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

      
        if (N < 1 || N > 100) {
            System.out.println("N out of constraints.");
            sc.close();
            return;
        }

        int min = sc.nextInt(); 

        for (int i = 1; i < N; i++) {
            int num = sc.nextInt();
            if (num < min) min = num;
        }

        System.out.println(min);
        sc.close();
    }
}
