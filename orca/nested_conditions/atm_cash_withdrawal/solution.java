import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int B = sc.nextInt();        
        String T = sc.next();        
        int W = sc.nextInt();        

        int limit;

        if (T.equals("savings")) {
            limit = 20000;
        } else {
            limit = 50000;
        }

        if (W > limit) {
            System.out.println("Transaction Limit Exceeded");
        }

        else if (W > B) {
            System.out.println("Insufficient Balance");
        }

        else {
            int remainingBalance = B - W;
            System.out.println("Withdrawal Successful: " + remainingBalance);
        }

        sc.close();
    }
}