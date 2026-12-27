import java.util.Scanner;
public class ProductReport_1D {
    public static void main(String[]args){
Scanner input=new Scanner(System.in);

        int number;
        double Vatamount=0,max=0,sum=0;
        System.out.println("Enter number of products: ");
        number=input.nextInt();

        String []name=new String[number];
        String []category =new String[number];
        Double []price=new Double[number];
        Double []vat =new Double[number];
        Double []PricewithVat=new Double [number];


        System.out.println("Enter Product's Name, Category and Price without VAT:  ");
        for(int i=0;i<number;i++){
            name[i]=input.next();
            category[i]=input.next();
            price[i]=input.nextDouble();

        }
        for(int i=0;i<number;i++){
            if(category[i].equalsIgnoreCase("Kids")){
                vat[i]=0.0;
            }
            else if(category[i].equalsIgnoreCase("Energy")){
                vat[i]=0.5;
            }
            else{
                vat[i]=0.1;
            }
            Vatamount=(price[i]*vat[i]);
            PricewithVat[i]=(price[i]+Vatamount);
            sum+=PricewithVat[i];
if (PricewithVat[i]>max){
    max=PricewithVat[i];
}

        }

System.out.println("Product     Price     vat     price VAT");
for(int i=0;i<number;i++){
    System.out.println(name[i]+"   "+price[i]+"   "+vat[i]+"   "+PricewithVat[i]);

}
System.out.print("The most expensive product with VAT is ProteinBar with price of BD"+max);
System.out.print("Total Bill with VAT = BD"+sum);






    }
}
