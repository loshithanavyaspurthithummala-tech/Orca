import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int P = sc.nextInt();
        int C = sc.nextInt();

        if (M >= 65 && P >= 55 && C >= 50) {
            int total = M + P + C;
            int mpTotal = M + P;

            if (total >= 190 || mpTotal >= 140) {
                System.out.println("Eligible");
            } else {
                System.out.println("Failed Total Criteria");
            }
        } 
        else {
            System.out.println("Failed Subject Criteria");
        }

        sc.close();
    }
}