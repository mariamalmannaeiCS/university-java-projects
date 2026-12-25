import java.util.Scanner;
public class InputUserBlood {
    public static void main(String[] args){
        {
            Scanner input = new Scanner(System.in);
            int patient = 1, suger, normal = 0, low = 0, high = 0, total = 0;
            System.out.print("enter the rate of blood suger of patient #1");
            suger = input.nextInt();
            while (suger != -1) {
                patient++;
                if (suger <= 140 && suger >= 70) {
                    normal++;
                } else if (suger < 70) {
                    low++;
                } else if (suger > 140) {
                    high++;
                }
                System.out.print("enter the rate of blood suger of patient#" + patient);
                suger = input.nextInt();

            }
            System.out.println("the number of normal blood suger:" + normal);
            System.out.println("the number of low blood suger:" + low);
            System.out.println("the number if high blood suger:" + high);
            total = normal + low + high;
            System.out.println("the total of patient:" + total);
        }
    }
}