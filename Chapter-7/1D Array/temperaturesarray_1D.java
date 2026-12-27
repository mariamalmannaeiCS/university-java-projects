import java.util.Scanner;

public class temperaturesarray_1D {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        double []temperatures = new double[7];
        double avrege=0,t ,sum=0;
        System.out.println("Enter 7 temperatures :");

        for ( int i=0;i<7;i++){
            temperatures[i] =input.nextDouble();
            sum+=temperatures[i];


        }
avrege=sum/7;
        System.out.println("The average temperature is "+avrege);

        for ( int i=0;i<7;i++){

if(temperatures[i]<avrege) {
    System.out.println(temperatures[i] + " below average");
}
    else if(temperatures[i]>avrege){
        System.out.println(temperatures[i]+" above average");

    }
    else {
    System.out.println(temperatures[i]+" the average");
    }
}








        }












}


