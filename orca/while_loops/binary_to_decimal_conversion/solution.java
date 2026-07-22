import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binaryStr = sc.nextLine().trim();

        if (!binaryStr.matches("[01]{1,10}")) {
            System.out.println("Error: Input must be a binary number with up to 10 digits (only 0 and 1).");
            sc.close();
            return;
        }

        int binary = Integer.parseInt(binaryStr);
        int decimal = 0;
        int base = 1; 

        while (binary > 0) {
            int lastDigit = binary % 10; 
            decimal += lastDigit * base; 
            base *= 2;                  
            binary /= 10;                
        }

        System.out.println( decimal);
        sc.close();
    }
}
