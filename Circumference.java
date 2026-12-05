import java.util.*;

public class Circumference {

    // Circumference of Circle
    public static double printCircumference(double radius) {
        return 2 * 3.14 * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius :");
        double r = sc.nextDouble();
        System.out.println("Circumference = " + printCircumference(r));
    }
}