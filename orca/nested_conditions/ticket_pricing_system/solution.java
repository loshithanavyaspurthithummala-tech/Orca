import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int D = sc.nextInt();

        boolean weekend = (D == 6 || D == 7);
        int price;

        if (A < 12) {
            if (weekend) {
                price = 150;
            } else {
                price = 100;
            }
        } 
        else if (A < 60) {
            if (weekend) {
                price = 300;
            } else {
                price = 200;
            }
        } 
        else {
            if (weekend) {
                price = 200;
            } else {
                price = 150;
            }
        }

        System.out.println(price);

        sc.close();
    }
}