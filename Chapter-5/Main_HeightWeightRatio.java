import java.util.Scanner;
public class Main_HeightWeightRatio {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        String grnder;
        double height,weight;
        System.out.print("input his/her gender, height and weight. ");
        grnder=input.next();
        height=input.nextDouble();
        weight=input.nextDouble();


        HeightWeightRatio  person1 =new HeightWeightRatio(grnder,height,weight);
        System.out.println("Gender:"+person1.getGender());
        System.out.println("Height:"+person1.getHeight());
        System.out.println("Weight"+person1.getWeight());




    }
}
