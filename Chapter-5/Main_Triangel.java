public class Main_Triangel {
    public static void main(String[] args) {

        Triangel t1 = new Triangel();

        t1.sideA = 3.2;
        t1.sideB = 5.0;
        t1.sideC = 4.0;

        System.out.println("The area is " + t1.area());

        System.out.println("The perimeter is " + t1.perimeter());
    }
}
