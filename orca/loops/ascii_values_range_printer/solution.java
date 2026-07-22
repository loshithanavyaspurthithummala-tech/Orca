import java.util.*;

public class AsciiRangePrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char c1 = sc.next().charAt(0);
        char c2 = sc.next().charAt(0);
        for (char ch = c1; ch <= c2; ch++) {
            System.out.println(ch + ": " + (int) ch);
        }

        sc.close();
    }
}
