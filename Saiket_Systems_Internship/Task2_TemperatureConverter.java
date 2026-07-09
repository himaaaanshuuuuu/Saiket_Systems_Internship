import java.util.Scanner;

public class Task2_TemperatureConverter {

    public static double toCelsius(double value, char fromScale) {
        switch (Character.toUpperCase(fromScale)) {
            case 'C':
                return value;
            case 'F':
                return (value - 32) * 5.0 / 9.0;
            case 'K':
                return value - 273.15;
            default:
                throw new IllegalArgumentException("Unknown scale: " + fromScale);
        }
    }

    public static double fromCelsius(double celsius, char toScale) {
        switch (Character.toUpperCase(toScale)) {
            case 'C':
                return celsius;
            case 'F':
                return (celsius * 9.0 / 5.0) + 32;
            case 'K':
                return celsius + 273.15;
            default:
                throw new IllegalArgumentException("Unknown scale: " + toScale);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continueConverting = true;

        
        System.out.println("     Temperature Converter (C / F / K)");
        

        while (continueConverting) {
            try {
                System.out.print("\nEnter the input scale (C = Celsius, F = Fahrenheit, K = Kelvin): ");
                char fromScale = sc.nextLine().trim().toUpperCase().charAt(0);

                System.out.print("Enter the output scale (C = Celsius, F = Fahrenheit, K = Kelvin): ");
                char toScale = sc.nextLine().trim().toUpperCase().charAt(0);

                System.out.print("Enter the temperature value: ");
                double value = Double.parseDouble(sc.nextLine().trim());

                double celsius = toCelsius(value, fromScale);
                double result = fromCelsius(celsius, toScale);

                System.out.printf("Result: %.2f%s = %.2f%s%n", value, fromScale, result, toScale);

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid numeric temperature value.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another conversion? (yes/no): ");
            String again = sc.nextLine().trim().toLowerCase();
            if (!again.equals("yes") && !again.equals("y")) {
                continueConverting = false;
            }
        }

        System.out.println("\nThank you for using the Temperature Converter!");
        sc.close();
    }
}
