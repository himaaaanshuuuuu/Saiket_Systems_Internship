import java.util.Scanner;

public class Task1_CalculatorApplication {

    public static double calculate(double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                if (num2 == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continueCalculating = true;

        
        System.out.println("   Welcome to the Java Calculator App");
        

        while (continueCalculating) {
            try {
                System.out.println("\nSelect an operation:");
                System.out.println("1. Addition (+)");
                System.out.println("2. Subtraction (-)");
                System.out.println("3. Multiplication (*)");
                System.out.println("4. Division (/)");
                System.out.print("Enter your choice (1-4): ");

                int choice = Integer.parseInt(sc.nextLine().trim());

                char operator;
                switch (choice) {
                    case 1: operator = '+'; break;
                    case 2: operator = '-'; break;
                    case 3: operator = '*'; break;
                    case 4: operator = '/'; break;
                    default:
                        System.out.println("Invalid choice! Please select between 1 and 4.");
                        continue;
                }

                System.out.print("Enter first number: ");
                double num1 = Double.parseDouble(sc.nextLine().trim());

                System.out.print("Enter second number: ");
                double num2 = Double.parseDouble(sc.nextLine().trim());

                double result = calculate(num1, num2, operator);
                System.out.printf("Result: %.2f %c %.2f = %.2f%n", num1, operator, num2, result);

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid numeric values.");
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String again = sc.nextLine().trim().toLowerCase();
            if (!again.equals("yes") && !again.equals("y")) {
                continueCalculating = false;
            }
        }

        System.out.println("\nThank you for using the Calculator App!");
        sc.close();
    }
}
