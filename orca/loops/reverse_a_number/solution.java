import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int reversed = 0;
        while (N > 0) {
            int digit = N % 10;      
            reversed = reversed * 10 + digit; 
            N /= 10;  
        }
        System.out.println(reversed);
        sc.close();
    }
}
