import java.util.Scanner;

public class DecimalToHexadecimal {
    
    // Method to convert decimal to hexadecimal using while loop
    public static String decimalToHex(int n) {
        if (n == 0) {
            return "0"; // Special case for zero
        }

        String hexChars = "0123456789ABCDEF";
        StringBuilder hexStr = new StringBuilder();

        while (n > 0) {
            int remainder = n % 16;
            hexStr.insert(0, hexChars.charAt(remainder)); // Prepend hex digit
            n /= 16; // Move to next digit
        }

        return hexStr.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int N = sc.nextInt();

            // Validate constraints
            if (N < 0 || N > 1_000_000) {
                System.out.println("Error: N must be between 0 and 10^6.");
            } else {
                String result = decimalToHex(N);
                System.out.println(result);
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a non-negative integer.");
        } finally {
            sc.close();
        }
    }
}
