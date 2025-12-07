//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.awt.Point;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("مبلغ کل وام(میلیون): ");
        float loan =  scanner.nextFloat();
        System.out.print(" بازپرداخت چند ساله؟");
        float years = scanner.nextFloat();
        System.out.print("درصد سود سالانه؟");
        float profit_of_years = scanner.nextFloat();
        float profit_of_month = profit_of_years / (12*100);
        float number_of_ghest = 12 * years;
        float month_profit2 = (1 + profit_of_month);
        double m = Math.pow(month_profit2,number_of_ghest);
        float ghest = loan * ((profit_of_month * (float) m) / ((float) m - 1));
        float sode = (ghest * number_of_ghest) - loan;
        System.out.println("مبلغ هر قسط(میلیون):" + ghest);
        System.out.println("سود وام(میلیون):" + sode);

    }
}