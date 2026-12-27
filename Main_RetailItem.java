public class Main_RetailItem {
    public static void main(String[]args){
        //input the data
        //(-,-,-,)the -: is = to the nekname
        RetailItem r1=new RetailItem("Desiner jeans",40,34.95);
        RetailItem r2=new RetailItem("jacket",12,59.95);
        RetailItem r3=new RetailItem("shirt",20,24.95);
//print the data using get
        System.out.println("The description of RetailItem 1 :"+r1.getDescription());
        System.out.println("The Unit of RetailItem 1:"+r1.getUnit());
        System.out.println("The price of RetailItem 1:"+r1.getPrice());

        System.out.println("The description of RetailItem 2 :"+r2.getDescription());
        System.out.println("The Unit of RetailItem 2:"+r2.getUnit());
        System.out.println("The price of RetailItem 2:"+r2.getPrice());

        System.out.println("The description of RetailItem 3 :"+r3.getDescription());
        System.out.println("The Unit of RetailItem 3:"+r3.getUnit());
        System.out.println("The price of RetailItem 3:"+r3.getPrice());
    }
}
