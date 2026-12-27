public class Triangel {

    double sideA = 0.0;
    double sideB = 0.0;
    double sideC = 0.0;

    public double area() {
        double S = (sideA + sideB + sideC) / 2;
        return Math.sqrt(S * (S - sideA) * (S - sideB) * (S - sideC));
    }
    public double perimeter() {
        return sideA + sideB + sideC;
    }
}
