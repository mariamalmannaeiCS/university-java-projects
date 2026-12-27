import java.util.Scanner;
public class inventories_1D {
public static void main(String[]args){
    Scanner input=new Scanner(System.in);
    int number;
     double cost=0;
    System.out.println("Enter number of inventories :");
    number=input.nextInt();

    String [] name=new String[number];
    int[]unit=new int[number];
    double[]price=new double[number];


double totalcost=0;
for(int i=0;i<number;i++) {
    System.out.print(" inventory’s name (String):");
    name[i] = input.next();
    System.out.print("number of new units(int) :");
    unit[i] = input.nextInt();
    System.out.print("the unit price (double):");
    price[i] = input.nextDouble();

    totalcost += (unit[i] * price[i]);
}
System.out.println("Total cost for all inventories = BD"+totalcost);
System.out.println("Name      New Units       Unit Price      Cost");
for(int i=0;i<number;i++) {
System.out.print(name[i]+"   "+unit[i]+"   "+price[i]+"    "+(unit[i]*price[i]));
System.out.println("  ");
}








}


















}
