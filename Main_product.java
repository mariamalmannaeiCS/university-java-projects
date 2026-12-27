public class Main_product {
    public static void main(String[]args){
        product p1=new product("printer",54.5);
        product p2=new product("laptop",155);

        System.out.println("The name of proudect 1 :"+p1.getname());
        System.out.println("The price of proudect 1:"+p1.getPrice());

        System.out.println("The name of proudect 2:"+p2.getname());
        System.out.println("The price of proudect 2:"+p2.getPrice());

        p1.reduceprice(5);
        p2.reduceprice(5);
        System.out.println("The new price of product1:"+p1.getPrice());
        System.out.println("The new price of proudect 2:" + p2.getPrice());

    }
}
