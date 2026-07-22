import java.util.*;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt(); 
        int Y = sc.nextInt();

        if (M < 1 || M > 12 || Y < 1 || Y > 9999) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        int days;

        switch (M) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                break;
            case 2:
                if (isLeapYear(Y)) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;
            default:
                days = -1; 
        }

        System.out.println(days);
        sc.close();
    }

    private static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}
