import java.util.Scanner;
public class InputCharacters {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);

        String sentence ;

        int countalphabete=0,countnonalpahabet=0;

        System.out.println("Enter line of carachters:");
        sentence= input.nextLine();

        for(int i=0; i<sentence.length() ;i++) {
            char ch = sentence.charAt(i);
            if (ch >= 'A' && ch <= 'z' || ch >='a' && ch<='z')
                countalphabete++;
             else
                countnonalpahabet++;
        }

            System.out.println("countalphabete:"+countalphabete);
        System.out.println("countnonalpahabet:"+countnonalpahabet);

        }
    }

