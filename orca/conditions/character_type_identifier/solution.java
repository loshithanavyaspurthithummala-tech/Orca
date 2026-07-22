import java.util.*;

public class CharacterTypeIdentifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        if (input.length() != 1) {
            System.out.println("Lowercase Alphabet");
            sc.close();
            return;
        }

        char C = input.charAt(0);

        if (C >= 'A' && C <= 'Z') {
            System.out.println("Uppercase Alphabet");
        } else if (C >= 'a' && C <= 'z') {
            System.out.println("Lowercase Alphabet");
        } else if (C >= '0' && C <= '9') {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }

        sc.close();
    }
}
