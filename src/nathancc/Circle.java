package nathancc;

import java.util.Scanner;

/**
 * r
 */
public class Circle implements Shape {
    double r;
    public static final double PI = 3.14159;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public double area() {
        return PI * r * r;
    }

    public static Circle inputCircle() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter radius of circle: ");
        double radius = scanner.nextDouble();
        return new Circle(radius);
    }
}
