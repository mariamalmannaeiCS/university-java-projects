import java.util.Scanner;
public class EmployeeData_1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;
        double GrossPay = 0, TaxAmt = 0, NetPay = 0, maxnetpey = 0,sumGroosPay=0;
        String maxname = "";
        System.out.println("Enter total number of employees: ");
        number = input.nextInt();

        String[] Name = new String[number];
        double[] HourlyRate = new double[number];
        double[] HoursWorked = new double[number];
        System.out.println("Enter Employee Data (Name, Rate, Hours): ");

        for (int i = 0; i < number; i++) {
            Name[i] = input.next();
            HourlyRate[i] = input.nextDouble();
            HoursWorked[i] = input.nextDouble();

        }
        System.out.println("Name    Rate      Hours Worked    GrossPay   TaxAmt     Netpay    ");
        System.out.println("    ");
        for (int i = 0; i < number; i++) {
            GrossPay = 0;
            NetPay = 0;
            TaxAmt = 0;
            GrossPay = HourlyRate[i] * HoursWorked[i];
            sumGroosPay+=GrossPay;
            if (GrossPay < 500) {
                TaxAmt =  0.05;
            } else if (GrossPay > 500) {
                TaxAmt = 0.12;
            }

            NetPay =(GrossPay -(GrossPay * TaxAmt));
            System.out.println(Name[i] + "   " + HourlyRate[i] + "    " + HoursWorked[i] + "     " + GrossPay + "    " + TaxAmt + "     " + NetPay);
        }
            for (int i = 0; i < number; i++) {
                if (maxnetpey < NetPay) {
                    maxnetpey = NetPay;
                    maxname = Name[i];
                }
            }

            System.out.println("The employee with Highest Net Pay: "+maxname+maxnetpey);
            System.out.println("Total Gross Pay Paid by Company: BD "+sumGroosPay);



    }
}
