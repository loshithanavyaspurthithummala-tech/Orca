import java.util.*;

public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.next();
        

        if (input.length() != 1 || input.charAt(0) < 'a' || input.charAt(0) > 'z') {
            System.out.println("Invalid input. Please enter a single lowercase letter a-z.");
            sc.close();
            return;
        }
        
        char ch = input.charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
        
        sc.close();
    }
}

