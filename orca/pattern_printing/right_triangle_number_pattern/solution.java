import java.util.Scanner;

public class RightTriangleNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            sc.close();
            return;
        }
        int N = sc.nextInt();

        if (N < 1 || N > 10) {
            System.out.println("N must be between 1 and 10.");
            sc.close();
            return;
        }

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                if (j < i) {
                    System.out.print(" "); 
                }
            }
            System.out.println(); 
        }

        sc.close();
    }
}
