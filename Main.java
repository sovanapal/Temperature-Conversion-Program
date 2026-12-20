
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== TEMPERATURE CONVERTER ===");

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        System.out.println("\nSelect original unit:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        System.out.print("Enter choice (1-3): ");
        int choice = sc.nextInt();

        double c, f, k;

        switch (choice) {
            case 1:
                c = temp;
                f = (c * 9 / 5) + 32;
                k = c + 273.15;
                break;

            case 2:
                f = temp;
                c = (f - 32) * 5 / 9;
                k = c + 273.15;
                break;

            case 3:
                k = temp;
                c = k - 273.15;
                f = (c * 9 / 5) + 32;
                break;

            default:
                System.out.println("Invalid unit selection!");
                sc.close();
                return;
        }

        if (k < 0) {
            System.out.println("Invalid temperature!");
        } else {
            System.out.println("\n=== RESULTS ===");
            System.out.printf("Celsius: %.2f °C%n", c);
            System.out.printf("Fahrenheit: %.2f °F%n", f);
            System.out.printf("Kelvin: %.2f K%n", k);
        }

        sc.close();
    }
}
