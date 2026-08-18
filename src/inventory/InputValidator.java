package inventory;

import java.util.Scanner;

public class InputValidator {

    // ==================== VALUE VALIDATION ====================

    public static boolean isValidPrice(double price) {
        return price > 0 && Double.isFinite(price);
    }

    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    public static boolean isValidMinimumStock(int minimumStock) {
        return minimumStock >= 0;
    }

    public static boolean isValidStockOperation(int quantity) {
        return quantity > 0;
    }


    // ==================== INTEGER INPUT ====================

    public static int getInt(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                scanner.nextLine();

                return value;

            }

            System.out.println(
                    "Invalid input. Please enter a whole number."
            );

            scanner.nextLine();
        }
    }


    // ==================== DECIMAL INPUT ====================

    public static double getDouble(
            Scanner scanner,
            String message
    ) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextDouble()) {

                double value = scanner.nextDouble();
                scanner.nextLine();

                return value;

            }

            System.out.println(
                    "Invalid input. Please enter a number."
            );

            scanner.nextLine();
        }
    }
}