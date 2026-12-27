public class HeightWeightRatio {
    private String gender;
    private double height;
    private double weight;

    public HeightWeightRatio(String gender, double height, double weight) {
        this.gender = gender;
        this.height = height;
        this.weight = weight;

    }

    public double getHeight() {
        return this.height;

    }
    public double getWeight() {
        return this.weight;
    }
    public String getGender() {
        return this.gender;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public boolean checkRatio() {
        if (gender.equalsIgnoreCase("male")) {
            return height > 95 && height < 105;
        }
        if (gender.equalsIgnoreCase("female")) {
            return height > 90 && height < 105;


        }
        return false;

    }
    public void showDetails(){
        System.out.print("Gnder:"+gender);
        System.out.print(" Height:"+height);
        System.out.print(" Weight:"+weight);
    }
}