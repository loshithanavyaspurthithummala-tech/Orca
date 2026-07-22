import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); 

        int count = 0;
        int temp = N;

       
        while (temp > 0) {
            temp /= 10; 
            count++;
        }

        System.out.println(count);
        sc.close();
    }
}
