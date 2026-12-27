import java.util.Scanner;
public class MallReport_1D {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        String [] mallNames = new String [8];
        double []  shopRents=new double [8];
        int  [] numShops = new int [8];
        double [] Avgshoperent=new double [8];
        String [] Remarks = new String [8];

        double sum=0;
        String type;

        System.out.println("Enter MALLS NAME,TOTAL SHOP RENTS AND NUMBER OF SHOPS:");
        for(int i=0;i<8;i++){
            mallNames[i]=input.next();
            shopRents[i]=input.nextDouble();
            numShops[i]=input.nextInt();


            sum+=shopRents[i];

        }
        double total=0;
        System.out.println("Average Shop Rental in Bahrain ="+(total=sum/8));

      for(int i=0;i<8;i++){
          Avgshoperent[i]=(shopRents[i]/numShops[i]);
         sum+=Avgshoperent[i];

      }
      for(int i=0;i<8;i++){
          if(Avgshoperent[i]>total){
              Remarks[i]="above average ";
          }
          else if(Avgshoperent[i]<total){
              Remarks[i]="below  average ";
          }
      }

        System.out.println("Name      ShopsRents    Shops    AvgShopRent       Remarks ");

        for(int i=0;i<8;i++){
            System.out.println(mallNames[i]+"    "+shopRents[i]+"    "+numShops[i]+"    "+Avgshoperent[i]+"   "+Remarks[i]);
        }
















    }
}
