
public class product {
    String name;
    double price;
    public product()
    {
        name="";
        price=0.0;

    }
    public product(String n,double p)
    {
        name=n;
        price=p;
    }
    public String getname()
    {
        return name;
    }
    public double getPrice()
    {
        return price;
    }

   // public void setName(String newname)
   // {
       // name=newname;
   // }
    //set :updat
   // public void setPrice(double newprice){
      //  price=newprice;
   // }

    public void reduceprice(double x)
    {
        price= price-x;
    }
}
