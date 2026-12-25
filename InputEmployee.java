//step1
import java.util.Scanner;
//step2
public class InputEmployee {
    public static void main(String[]agrs){
        //step3
        String Firstname1,Lastname1;
        Double salary1,percent1,new_salary1;
        //step4
        Scanner input= new Scanner (System.in);

        //step4
        System.out.println("Enter the first name of the 1st employee:");
        Firstname1=input.next();

        System.out.println("Enter the last name of the 1st employee:");
        Lastname1=input.next();

        System.out.println("Enter the salary of the 1st employee:");
        salary1=input.nextDouble();

        System.out.println("Enter the persent of the 1s employee:");
        percent1=input.nextDouble();
        //step5

        new_salary1=salary1*percent1;
        System.out.println("The new salary is:"+Firstname1+""+Lastname1+" is "+new_salary1);



    }

}
