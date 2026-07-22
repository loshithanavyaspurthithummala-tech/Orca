import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0; 
        int number;


        while (true) {
            number = scanner.nextInt(); 
            if (number == 0) { 
                break; 
            }
            sum += number; 
        }

        System.out.println(sum); 
        scanner.close();
    }
}