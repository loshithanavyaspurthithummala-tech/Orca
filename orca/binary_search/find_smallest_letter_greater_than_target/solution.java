import java.util.*;

public class SmallestLetterGreaterThanTarget {
    public char nextGreatestLetter(char[] letters, char target) {
        int left = 0, right = letters.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (letters[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return letters[left % letters.length];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] letterStrings = sc.nextLine().split(" ");
        char[] letters = new char[letterStrings.length];
        for (int i = 0; i < letterStrings.length; i++) {
            letters[i] = letterStrings[i].charAt(0);
        }

       
        char target = sc.nextLine().charAt(0);

        SmallestLetterGreaterThanTarget solver = new SmallestLetterGreaterThanTarget();
        System.out.println(solver.nextGreatestLetter(letters, target));
    }
}
