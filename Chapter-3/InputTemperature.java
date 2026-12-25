//step1
import java.util.Scanner;
//step2
 public class InputTemperature
{ public static void main(String []args)
    {
        Scanner input=new Scanner(System.in);
        double avg,current_Temp,exp_Temp;
        //ave=متوسط درجة الحرارة current_Temp=درجة الحرارة الحالية exp_Temp=درجة الحرارة المتوقعه
        //input
        System.out.println("Enter temperature median value and current temperature  ");
        avg=input.nextDouble();
        current_Temp=input.nextDouble();
        //processing
        exp_Temp=2*avg-current_Temp;
        //output
        System.out.println("Expected temperature : "+exp_Temp);

    }
}
