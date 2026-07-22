import java.util.*;

public class TriangleTypeClassifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

 
        if (A < 1 || B < 1 || C < 1 || A > 1000 || B > 1000 || C > 1000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        if (A + B <= C || A + C <= B || B + C <= A) {
            System.out.println("Invalid");
        } 

        else if (A == B && B == C) {
            System.out.println("Equilateral");
        } 
        else if (A == B || B == C || A == C) {
            System.out.println("Isosceles");
        } 
        else {
            System.out.println("Scalene");
        }

        sc.close();
    }
}
