import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int S = sc.nextInt(); 
        int L = sc.nextInt(); 

        int difference = S - L;

        if (difference <= 0) {
            System.out.println("No Fine");
        } 
        else if (difference <= 10) {
            System.out.println("Fine: 500");
        } 
        else if (difference <= 20) {
            System.out.println("Fine: 1000");
        } 
        else {
            System.out.println("Fine: 2000");
        }

        sc.close();
    }
}