import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong(); 

        if (N < 1 || N > 1_000_000_000L) {
            System.out.println("Input value out of constraints.");
            sc.close();
            return;
        }

        long original = N;
        long reversed = 0;

        while (N > 0) {
            long digit = N % 10;
            reversed = reversed * 10 + digit;
            N /= 10;
        }


        if (original == reversed) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}
