import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int decimal = sc.nextInt();

        if (decimal < 0 || decimal > 1000) {
            sc.close();
            return;
        }

        if (decimal == 0) {
            System.out.println("0");
            sc.close();
            return;
        }

        String binary = "";
        int temp = decimal;
        while (temp > 0) {
            int remainder = temp % 2;       
            binary = remainder + binary;   
            temp /= 2;                       
        }

        System.out.println(binary);
        sc.close();
    }
}
