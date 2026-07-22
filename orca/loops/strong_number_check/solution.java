import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
   
        int[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
        
        int originalNumber = n;
        int sum = 0;
        
    
        while (n > 0) {
            int digit = n % 10;    
            sum += factorials[digit]; 
            n = n / 10;             
        }
        
        if (sum == originalNumber) {
            System.out.println("Strong");
        } else {
            System.out.println("Not Strong");
        }
        
        sc.close();
    }
}