import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double W = sc.nextDouble();
        int Z = sc.nextInt();

        int cost;

        if (Z == 1) {
            if (W <= 5) {
                cost = 50;
            } else if (W <= 20) {
                cost = 100;
            } else {
                cost = 200;
            }
            System.out.println(cost);
        } 
        else if (Z == 2) {
            if (W <= 5) {
                cost = 100;
            } else if (W <= 20) {
                cost = 250;
            } else {
                cost = 500;
            }
            System.out.println(cost);
        } 
        else if (Z == 3) {
            if (W <= 5) {
                cost = 500;
            } else if (W <= 20) {
                cost = 1500;
            } else {
                cost = 3000;
            }
            System.out.println(cost);
        } 
        else {
            System.out.println("Invalid Zone");
        }

        sc.close();
    }
}