import java.util.Scanner;
public class InputStudentGPA {
    public static void main(String[]args){

        Scanner input = new Scanner(System.in);
        double GPA;
        int ID,studentgraduate=0,studentnumber=1;

        System.out.print("Enter studint#1 Id:");
        ID = input.nextInt();

        while (ID>=0){
            System.out.print("Enter Studint#" +studentnumber+" GPA:");
            GPA =input.nextDouble();
            studentnumber++;
            if (GPA>=2.0) {
                studentgraduate++;
            }
            System.out.print("Enter studint#"+studentnumber+" Id:");
            ID= input.nextInt();
        }
        System.out.print("number of student graduate:"+studentgraduate);












    }
}
