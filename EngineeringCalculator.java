
// Simple Engineering Calculator in Java
import java.util.Scanner;

public class EngineeringCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nEngineering Calculator");
            System.out.println("1. Calculate Stress");
            System.out.println("2. Calculate Strain");
            System.out.println("3. Calculate Young's Modulus");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Force (N): ");
                    double force = sc.nextDouble();
                    System.out.print("Enter Area (m^2): ");
                    double area = sc.nextDouble();
                    System.out.println("Stress = " + (force / area) + " N/m^2");
                    break;
                case 2:
                    System.out.print("Enter Change in Length (m): ");
                    double dLength = sc.nextDouble();
                    System.out.print("Enter Original Length (m): ");
                    double oLength = sc.nextDouble();
                    System.out.println("Strain = " + (dLength / oLength));
                    break;
                case 3:
                    System.out.print("Enter Stress (N/m^2): ");
                    double stress = sc.nextDouble();
                    System.out.print("Enter Strain: ");
                    double strain = sc.nextDouble();
                    System.out.println("Young's Modulus = " + (stress / strain) + " N/m^2");
                    break;
                case 4:
                    System.out.println("Exiting Calculator. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
        sc.close();
    }
}
