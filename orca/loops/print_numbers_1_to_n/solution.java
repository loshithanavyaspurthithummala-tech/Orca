import java.util.Scanner;
public class Countdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            System.out.print(i); 
            if(N>1)
            {
                            System.out.print(" "); 

            }
            
        }

        sc.close();
    }
}
