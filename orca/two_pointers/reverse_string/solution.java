import java.util.Scanner;

public class ReverseStringInPlace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();
        char[] s = input.toCharArray();

        reverseString(s);

        System.out.println(new String(s));

        sc.close();
    }

    public static void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}
