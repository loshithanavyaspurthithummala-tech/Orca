import java.util.*;

public class ReverseWordOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String line = sc.nextLine();

        if (line.length() > 150) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        String[] words = line.trim().split("\\s+");

        if (words.length != 3) {
            System.out.println("Invalid");
            sc.close();
            return;
        }
        for (String w : words) {
            if (!w.matches("[a-z]+")) { 
                System.out.println("Invalid");
                sc.close();
                return;
            }
        }

        System.out.println(words[2] + " " + words[1] + " " + words[0]);

        sc.close();
    }
}
