
import java.util.*;

public class CheckDivisibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();


        if (N < 1 || N > 10000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

  
        if (N % 3 == 0 && N % 5 == 0) {
            System.out.println("FizzBuzz");
        } else if (N % 3 == 0) {
            System.out.println("Fizz");
        } else if (N % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println(N);
        }

        sc.close();
    }
}
