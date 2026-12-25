import java.util.Scanner;

public class NestedLoop1To6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1, number2;
//input :
        System.out.print("Enter first number: ");
        number1 = input.nextInt();
        System.out.print("Enter second number:");
        number2 = input.nextInt();

//nigativ to positive
        if (number1 < 0) {
            number1 = -number1;
        }

        if (number2 < 0) {
            number2 = -number2;
        }

        //seap :
        if (number1 > number2) {
            //save the nuber of the fist one ;
            int tamp;
            tamp = number1;
            //swap part
            number1 = number2;
            number2 = tamp;
        }
        //the print shape part:
        for (int row = number1; row <= number2; row++) {
            for (int col = 1; col <= 10; col++) {
                System.out.print(row * col);
                if (col < 10)
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
