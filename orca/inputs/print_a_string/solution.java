import java.util.*;

public class PrintAString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine(); 
        if (S.length() < 1 || S.length() > 100) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        System.out.println(S);

        sc.close();
    }
}
