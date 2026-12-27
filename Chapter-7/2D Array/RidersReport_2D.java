public class RidersReport_2D {
    public static void displayRidersReport(int[][] riders) {

        double index = 0, max = 0, maxindex = 0;

        for (int row = 0; row < riders.length; row++) {
            double sum = 0;
            index = row;
            for (int col = 0; col < riders[row].length; col++) {
                sum += riders[row][col];

            }
            if (sum > max) {
                max = sum;
                maxindex = index;
            }
        }
        System.out.println("city" + maxindex + "has the highest of riders=" + max);


    }

    public static void main(String[] args) {
        int[][] riders = {{10, 15, 20, 25, 30}, {10, 10, 15, 20, 25}, {20, 20, 25, 20, 20}, {10, 10, 10, 15, 10}};
        displayRidersReport(riders);
    }
}

