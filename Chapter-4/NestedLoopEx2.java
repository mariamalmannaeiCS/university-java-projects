import java.util.Scanner;
public class NestedLoopEx2 {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
int number;
        System.out.print(" Enter a positive integer N between 1-15");
        number=input.nextInt();
        do {
            System.out.print("Enter a positive integer N between 1-15: ");
            number = input.nextInt();
        } while (number< 1 || number > 15);


        for(int row=number;row>=1;row--){
           for(int col=1;col<=row;col++) {
               if (col % 2 == 1)
                   System.out.print(" *");
              if (col%2==0)
                   System.out.print(" +");
           }

           System.out.println();
       }








    }
}
