import java.util.Scanner;
public class Main_CycilsRacer {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String name ;
        double distance;
        double time;

        System.out.println("Enter  first name, distance traveled and time elapsed");
        name=input.next();
        distance=input.nextDouble();
        time=input.nextDouble();


        CyclistRacer racer1=new CyclistRacer(name,distance,time);
        CyclistRacer racer2=new CyclistRacer("Khalid",40.2,7200.0);

        if(racer1.isFaster(racer2)){
            racer1.displayDetails();

        }
        else if(racer2.isFaster(racer1)){
            racer2.displayDetails();
        }









    }
}
