import java.util.Scanner;
public class Main_Football {
    public static void main(String[]args){

        Scanner input=new Scanner(System.in);
        String name;
        int numberwin,leenumber, newnumber;
System.out.println("enter the name:");
name=input.next();
System.out.println(" the number of wins:");
numberwin=input.nextInt();
System.out.println("the number of losses for a team:");
leenumber=input.nextInt();

        Football t1=new Football(name,numberwin,leenumber);


if (t1.hasgoodrecord()){
System.out.println(t1.getfname());

System.out.println(t1.getwins());

System.out.println(t1.getlosses());


}
else {
    newnumber=(leenumber-numberwin);
    System.out.println("the number of wins needed to make the team have good record:  "+newnumber);
}













    }
}

