import java.util.Scanner;

public class RepeatStringNTimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Read the string S
            if (!sc.hasNextLine()) {
                System.out.println("Error: No string input provided.");
                return;
            }
            String S = sc.nextLine().trim();

            // Read the integer N
            if (!sc.hasNextInt()) {
                System.out.println("Error: Second input must be an integer.");
                return;
            }
            int N = sc.nextInt();

            // Validate N
            if (N < 0) {
                System.out.println("Error: N must be non-negative.");
                return;
            }

            // Print S N times separated by a space
            for (int i = 0; i < N; i++) {
                System.out.print(S);
                if (i < N - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println(); // End with a newline

        } finally {
            sc.close();
        }
    }
}
