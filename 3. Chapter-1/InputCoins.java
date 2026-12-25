
import java.util.Scanner;

public class InputCoins {
    public static void main(String[]agrs){


        Scanner input = new Scanner(System.in);
        String code1, code2;
        double amount, rate, converted_Amount1, converted_Amount2;

        System.out.println("Enter the currency codes ,amount and rate");
        code1 = input.next();
        code2 = input.next();
        amount = input.nextDouble();
        rate = input.nextDouble();

        converted_Amount1 = amount * rate;
        converted_Amount2 = amount / rate;

        System.out.println(code1 +"" + amount + "=" + code2 + converted_Amount1);
        System.out.println(code2 + "" + amount + "=" + code1 + "" + converted_Amount2);

    }
}
