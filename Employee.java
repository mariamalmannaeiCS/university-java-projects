public class Employee {
    public String firstname;
    private double payRate;
    public double   normalHours;
    public double   extraHours;


    public Employee(String firstname,double payRate,double normalHours,double extraHours){
       this.firstname=firstname;
       setPayRate(payRate);
       this.normalHours=normalHours;
       this.extraHours=extraHours;
    }

    public double getpayRate(){
        return payRate;
    }

   public  void setPayRate(double pr){

        if (pr<0)
            System.out.println("invalid pay rate");
        else
            this.payRate=pr;
    }
    //first name get /update
    public String getFirstname(){
        return firstname;
    }

   public void setFirstname(String nam){
      this.firstname=nam;
   }
   //normalhours get/updat

   public double getnormalhours(){
        return normalHours;
   }
   public void setnormalhours(double nh){
        this.normalHours=nh;
   }
   //extrahours get/updat
   public double getextrahours(){
        return extraHours;
   }
   public void setExtraHours(double exh){
        this.extraHours=exh;
   }
   //calcpay get with the calculation

    public double calcPay() {
        double normalpay=payRate*normalHours;
        double extrapay=payRate*extraHours*2;
        return normalpay+extrapay;
    }
    //print mathod to print the output
    public void print(){
        System.out.println("Employee Name"+firstname);
       System.out.println("Normal hours:"+normalHours);
       System.out.println("Extra hours:"+extraHours);
        System.out.println("  Hourly Rate: BD"+payRate);
       System.out.println("Pay Amount: BD"+calcPay());
    }




}
