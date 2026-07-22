import java.util.*;

public class ProfitOrLossPercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double CP = sc.nextDouble();
        double SP = sc.nextDouble();

        if (CP < 0.01 || CP > 100000 || SP < 0.01 || SP > 100000) {
            System.out.println("Invalid");
            sc.close();
            return;
        }

        if (SP > CP) {
            double profit = SP - CP;
            double profitPercent = (profit / CP) * 100;
            System.out.printf("Profit of %.2f%%%n", profitPercent);
        } else if (SP < CP) {
            double loss = CP - SP;
            double lossPercent = (loss / CP) * 100;
            System.out.printf("Loss of %.2f%%%n", lossPercent);
        } else {
            System.out.println("No Profit No Loss");
        }

        sc.close();
    }
}
