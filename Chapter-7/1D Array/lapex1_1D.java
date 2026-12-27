import java.util.Scanner;
public class lapex1_1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //1
        int size;
        System.out.println("Enter Array Size:");
        size = input.nextInt();

        //2
        int[] list = new int[size];
        System.out.println("Enter Array Elements :");

        for (int i = 0; i < size; i++) {
            list[i] = input.nextInt();
        }
//4
            //even %2=0
        System.out.println("Even numbers in the list:");
            for (int i=0; i < size; i++) {

                if (list[i]%2==0) {

                    System.out.println(list[i]);
                }

            }

            //odd %2=1
        System.out.println("Odd numbers in the list:");
            for (int i= 0; i < size; i++) {

                if (list[i]%2==1) {

                    System.out.println(list[i]);
                }

            }


        }

    }
