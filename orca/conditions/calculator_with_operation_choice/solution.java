import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println(A + B);
                break;
            case '-':
                System.out.println(A - B);
                break;
            case '*':
                System.out.println(A * B);
                break;
            case '/':
                if (B == 0) {
                    System.out.println("Error");
                } else {
                    System.out.printf("%.2f", (double) A / B);
                }
                break;
            default:
                System.out.println("Error");
        }

        sc.close();
    }
}