import java.util.Scanner;
public class InputHeightAndWeight {
    public static void main(String[]args)
    {
        double Height;
        Scanner input=new Scanner(System.in);


        System.out.println("Enter the height:");
        //input place
        Height=input.nextDouble();
        //process
        if (Height>=140 && Height<=240)
        {

            //print result
            System.out.println("your ideal weight is: "+(Height-100));

        }
        else
        System.out.println("invalid height");

    }



}
