public class CyclistRacer {
    private String name;
    private double distance;
    private double time;

    public CyclistRacer(String name, double distance, double time) {
        this.name = name;
        this.distance = distance;
        this.time = time;

    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;

    }

    private double calculateSpeed() {
        return distance / time;

    }

    public boolean isFaster(CyclistRacer other ) {
        return calculateSpeed()>other.calculateSpeed();



    }

    public void displayDetails(){
        System.out.println("name: " + name);
        System.out.println("distance: " + distance);
        System.out.println("time: " + time);


}









}

