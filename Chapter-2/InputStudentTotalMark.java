//step1
import java.util.Scanner;

//step2
public class InputStudentTotalMark {
    //
    public static final double QUIZE_MARKS=25;
    public static final double MED_MARKS=35;
    public static final double FAINAL_MARKS=40;
//
    public static void main(String[]agrs){

        //step3
        double q1,q2,q3,med,final_marks,total ,avr_quize_mark;
        Scanner input =new Scanner(System.in);
        //step4 quiz part
        System.out.println("enter 1 quize marks of 5:");
        q1=input.nextDouble();
        System.out.println("enter 2 quize marks of 5:");
        q2=input.nextDouble();
        System.out.println("enter 3quize marks of 5:");
        q3=input.nextDouble();

        //step5 mid
        System.out.println("enter med marks of 30 :");
        med=input.nextDouble();

        //step 6 final marks
        System.out.println("enter final marks of 70:");
        final_marks=input.nextDouble();

        //step7 total quize marks
         avr_quize_mark=(q1+q2+q3)/3;

        //step4  total marks
        double quiz_25=(avr_quize_mark*QUIZE_MARKS)/5;
        double med_30=(med*MED_MARKS)/30;
        double final_40=(final_marks*FAINAL_MARKS)/70;

        total=quiz_25+med_30+final_40;
        System.out.println("total marks :"+ total);








    }
}
