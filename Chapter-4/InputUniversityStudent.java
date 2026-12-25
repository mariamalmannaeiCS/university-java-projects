import java.util.Scanner;
public class InputUniversityStudent {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);

        String Studentname,maxname="";
        char gender;
int ganterfcont=0,gendermcont=0,ahmad=0,GPAcont=0;
double GPA,max=0,femasum=0,malsum=0;


        System.out.println("Enter student name:");
        Studentname=input.next();

        while (! Studentname.equalsIgnoreCase("Stop")) {
            System.out.println("Enter the geder :");
            gender = input.next().charAt(0);

            System.out.print("Enter the GPA:");
            GPA = input.nextDouble();

            if (Studentname.equalsIgnoreCase("Ahmad")) {
                ahmad++;}

            if (GPA > 3.0) {
                GPAcont++;}

            if (GPA > max){
                max = GPA;
            maxname = Studentname;}

            if (gender == 'f' || gender == 'F') {
                femasum += GPA;
                ganterfcont++;

            }
            else if (gender == 'M' || gender == 'm') {
                malsum += GPA;
                gendermcont++;}

            System.out.println("Enter student name:");
            Studentname=input.next();}


        System.out.println("Number of student the name ahmad :"+ahmad);
        System.out.println("The number of student that had GPA >3.0:"+GPAcont);
        System.out.println("The higst student GPA name :"+maxname);
        System.out.println("the averge  GPA of femail student:"+(femasum/ganterfcont));
        System.out.println("the averge  GPA of mail student:"+(malsum/gendermcont));

    }
}
