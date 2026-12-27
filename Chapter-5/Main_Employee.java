import java.util.Scanner;
public class Main_Employee {
    public static void main(String[] args) {
       Scanner input =new Scanner(System.in);

       String name;
       double payRate,normalHours,extraHours,calcRate=0;
       //print the input q
        System.out.println("the employee name:");
        name=input.next();

        System.out.println("pay rate:");
        payRate=input.nextDouble();

        System.out.println("normal hours worked:");
        normalHours=input.nextDouble();

        System.out.println(" extra hours worked:");
        extraHours=input.nextDouble();

      Employee e=new Employee(name,payRate,normalHours,extraHours);
      //return to the print mathod

e.print();






    }
}
