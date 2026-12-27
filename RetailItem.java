public class RetailItem {
    String description;
    int unit;
    double price;
//chous a nekname to useit in the (inut data )
    public RetailItem(String n,int p,double U)//the typ/nekname
    {
        //the variabel=nekname
        description=n;
        unit=p;
        price=U;
    }
    //mathod to get or accsesser
    public String getDescription() {
        return description;
    }
    public int getUnit() {
        return unit;
    }
    public double getPrice(){
        return price;
    }



    //updat
    public void setDescription(String dec)
    {
        description=dec;
    }
    public void setUnit(int newunit)
    {
        unit=newunit;
    }
    public void setPrice(double newprice)
    {
        price=newprice;
    }


}
