//step1
import java.util.Scanner;
//step2
public class InchesToCentimeters {
    public static final double ALI=2.54; //conestent متغير ثابت
    public static void main(String[]agrs)
    {
        //step 3
        double inch,cent;

        //step4
        System.out.print("enter the distance in inch:");
        Scanner input=new Scanner(System.in);
        inch=input.nextDouble();
        cent=inch*ALI;

                //step5
        System.out.println("the distance in inch is :"+cent );
    }
}
