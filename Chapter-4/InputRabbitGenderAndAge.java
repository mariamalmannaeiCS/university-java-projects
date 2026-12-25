import java.util.Scanner;
public class InputRabbitGenderAndAge {
    public static void main(String[]args){

        Scanner in=new Scanner(System.in);
        int age;
        char gender;


        int count=1 , femaltotal=0,maletotal=0;
        while (count<=10) {
            System.out.print("Enter the rabbit age :#"+count);
            age=in.nextInt();
            System.out.print("enter the rabbit gender:#"+count);
            gender=in.next().charAt(0);
            count++;
            if(gender=='M'|| gender=='m')
            {
              maletotal++;
            }
             else if (gender=='f'|| gender=='F') {
                 femaltotal++;

            }

        }
        System.out.print("femaltotal:"+femaltotal);
        System.out.print("maletotal:"+maletotal);
    }
}
