package nathancc;

import java.util.Scanner;

/**
 * 
 */
public class NathanCC {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose shape to calculate area:");
        System.out.println("1 - Circle");
        System.out.println("2 - Cone");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            Circle circle = Circle.inputCircle();
            System.out.printf("Circle area with radius %.2f = %.2f\n", circle.r, circle.area());
        } else if (choice == 2) {
            Cone cone = Cone.inputCone();
            System.out.printf("Cone surface area with radius %.2f and height %.2f = %.2f\n",
                    cone.r, cone.h, cone.area());
        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}
