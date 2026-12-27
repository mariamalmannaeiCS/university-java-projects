public class ParkingFees_2D {
    public static void computeParkingFees(int[][] hours) {


        for (int row = 0; row < 3; row++) {
            double totaltime = 0, totalfee = 0;
            for (int col = 0; col < hours[row].length; col++) {
                int time = hours[row][col];

                totaltime += time;
                if (time <= 2) {
                    totalfee += 2;

                } else if (time <= 5) {
                    totalfee += 5+(time *0.1);

                } else if (time > 5) {
                    totalfee += 10 +(time* 0.15);

                }
            }
            System.out.println("Section:" + (row + 1) + "Total Parking Time: " + totaltime + " hours, Total Fee: BD " + totalfee);

        }
    }
    public static void main(String[] args) {
        int[][] hours = {
                {1,3,6,2,4,8,1},
                {5,1,7,3,2,5,4},
                {6,2,8,4,7,3,5}
        };
        computeParkingFees(hours);
    }
}