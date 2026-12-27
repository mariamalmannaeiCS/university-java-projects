import java.util.Scanner;
public class lapex2_1D {
    public static void main(String[] args){
Scanner input =new Scanner(System.in);
int size,sump=0,sumn=0,countp=0,countn=0;

//1
System.out.println("Enter Array Size:");
size=input.nextInt();
//2
int []list=new int[size];
//3
System.out.println("Enter Array values:");
for (int i=0; i<size;i++) {
    list[i]=input.nextInt();
}
//4
for (int i=0;i<size;i++) {
    if (list[i] > 0) {
        countp++;
        sump += list[i];
    }



    else  {
        countn++;
        sumn += list[i];
    }
}

        System.out.println("Average of positive numbers in the list");


            System.out.println(sump/countp);

        System.out.println("Average of negative numbers in the list");
        System.out.println(sumn/countn);





    }

}
