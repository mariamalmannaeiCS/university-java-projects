//step1
import java.util.Scanner;
//step2
public class InputStudentID {
    public static void main(String[]agrs){
        //step3
        int id; //id is a number int
        String name; // the name type is String

        //step4
        Scanner input=new Scanner(System.in);

        //Step5 the qustion and input of name
        System.out.print("Enter your stb  :");
        name=input.next();

        //step5 the qustion and input of id
        System.out.print("enter the student id:");
        id=input.nextInt();

        //step6 ptint the num and id
        System.out.println("the student num:"+name);
           System.out.print("the  acdemic year is :"+id/100000);



    }
}
