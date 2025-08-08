package nathancc;

import java.util.Scanner;

public class Cone implements Shape {
    double r;
    double h;

    public Cone(double r, double h) {
        this.r = r;
        this.h = h;
    }

    public double getRadius() {
        return r;
    }

    public double getHeight() {
        return h;
    }

    @Override
    public double area() {
        double l = Math.sqrt(r * r + h * h);
        return Math.PI * r * (r + l);
    }

    public double volume() {
        return (1.0 / 3) * Math.PI * r * r * h;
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
