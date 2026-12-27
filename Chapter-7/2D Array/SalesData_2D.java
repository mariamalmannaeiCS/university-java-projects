public class SalesData_2D {
    public static void computeSalesData(int [][]sales){
        double sum=0,netprofil=0,max=0,maxrow=0;
        for(int row=0;row< sales.length;row++){
            sum=0;
            for (int col=0;col<sales[row].length;col++){
                sum+=sales[row][col];
            }
            netprofil=(sum-5);
System.out.println("Category"+(row+1) +"Total Profit: "+sum+"BD, Net Profit: "+netprofil+"BH");

if(max<netprofil){
    max=netprofil;
    maxrow=row+1;
}    }
        System.out.println("Highest Net Profit achieved by Category"+maxrow+"("+max+"BD)");

    }

         public static void main(String[]args) {

            int[][] sales = {
                    {20, 15, 25, 10, 30},
                    {5, 12, 18, 7, 15},
                    {30, 25, 35, 15, 40}
            };

            computeSalesData(sales);







    }
}
