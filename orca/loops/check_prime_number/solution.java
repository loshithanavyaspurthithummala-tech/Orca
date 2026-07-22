import java.util.Scanner;

public class CheckPrimeDirect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); 

        if (N <= 1) {
            System.out.println("Not Prime");
            sc.close();
            return;
        }

 
        for (int i = 2; i <= N / 2; i++) {
            if (N % i == 0) {
                System.out.println("Not Prime");
                sc.close();
                return; 
            }
        }

       
        System.out.println("Prime");
        sc.close();
    }
}
