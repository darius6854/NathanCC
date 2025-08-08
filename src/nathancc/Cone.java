package nathancc;

import java.util.Scanner;

/**
 * 
 */
public class Cone implements Shape {
    double r;
    double h;
    public static final double PI = 3.14159;

    public Cone(double r, double h) {
        this.r = r;
        this.h = h;
    }

    @Override
    public double area() {
        double l = Math.sqrt(r * r + h * h); 
        return PI * r * (r + l);  
    }

    public static Cone inputCone() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter radius of cone: ");
        double radius = scanner.nextDouble();
        System.out.print("Enter height of cone: ");
        double height = scanner.nextDouble();
        return new Cone(radius, height);
    }
}
