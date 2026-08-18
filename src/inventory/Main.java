package inventory;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProductDAO productDAO = new ProductDAO();

        while (true) {

            displayMainMenu();

            int choice = InputValidator.getInt(
                    scanner,
                    "Enter your choice: "
            );

            switch (choice) {

                case 1:
                    addProduct(scanner, productDAO);
                    break;

                case 2:
                    viewProducts(scanner, productDAO);
                    break;

                case 3:
                    searchProduct(scanner, productDAO);
                    break;

                case 4:
                    updateProduct(scanner, productDAO);
                    break;

                case 5:
                    deleteProduct(scanner, productDAO);
                    break;

                case 6:
                    stockIn(scanner, productDAO);
                    break;

                case 7:
                    stockOut(scanner, productDAO);
                    break;

                case 8:
                    productDAO.viewLowStockProducts();
                    break;

                case 9:
                    System.out.println(
                            "Thank you for using Inventory Management System."
                    );

                    scanner.close();
                    return;

                default:
                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }
        }
    }


    // ==================== MAIN MENU ====================

    private static void displayMainMenu() {

        System.out.println("\n========================================");
        System.out.println("       INVENTORY MANAGEMENT SYSTEM");
        System.out.println("========================================");

        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Stock In");
        System.out.println("7. Stock Out");
        System.out.println("8. Low Stock Products");
        System.out.println("9. Exit");
    }


    // ==================== ADD PRODUCT ====================

    private static void addProduct(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        double price = InputValidator.getDouble(
                scanner,
                "Enter price: "
        );

        int quantity = InputValidator.getInt(
                scanner,
                "Enter quantity: "
        );

        int minimumStock = InputValidator.getInt(
                scanner,
                "Enter minimum stock level: "
        );

        if (!InputValidator.isValidPrice(price)) {

            System.out.println("Price must be greater than 0.");
            return;
        }

        if (!InputValidator.isValidQuantity(quantity)) {

            System.out.println("Quantity cannot be negative.");
            return;
        }

        if (!InputValidator.isValidMinimumStock(minimumStock)) {

            System.out.println("Minimum stock cannot be negative.");
            return;
        }

        Product product = new Product(
                name,
                category,
                price,
                quantity,
                minimumStock
        );

        productDAO.addProduct(product);
    }


    // ==================== VIEW PRODUCTS ====================

    private static void viewProducts(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        while (true) {

            System.out.println("\n========== VIEW PRODUCTS ==========");

            List<String> categories = productDAO.getCategories();

            int option = 1;

            for (String categoryName : categories) {

                System.out.println(
                        option + ". " + categoryName
                );

                option++;
            }

            int allCategoriesOption = option;
            int backOption = option + 1;

            System.out.println(
                    allCategoriesOption + ". All Categories"
            );

            System.out.println(
                    backOption + ". Back"
            );

            int categoryChoice = InputValidator.getInt(
                    scanner,
                    "Enter your choice: "
            );

            if (categoryChoice >= 1 &&
                    categoryChoice <= categories.size()) {

                String selectedCategory =
                        categories.get(categoryChoice - 1);

                productDAO.viewProductsByCategory(
                        selectedCategory
                );

            } else if (categoryChoice == allCategoriesOption) {

                productDAO.viewAllProducts();

            } else if (categoryChoice == backOption) {

                return;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }


    // ==================== SEARCH PRODUCT ====================

    private static void searchProduct(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        int searchId = InputValidator.getInt(
                scanner,
                "Enter product ID: "
        );

        productDAO.searchProductById(searchId);
    }


    // ==================== UPDATE PRODUCT ====================

    private static void updateProduct(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        int updateId = InputValidator.getInt(
                scanner,
                "Enter product ID to update: "
        );

        if (!productDAO.productExists(updateId)) {

            System.out.println(
                    "Product with ID " +
                            updateId +
                            " not found."
            );

            return;
        }

        System.out.print("Enter new product name: ");
        String updateName = scanner.nextLine();

        System.out.print("Enter new category: ");
        String updateCategory = scanner.nextLine();

        double updatePrice = InputValidator.getDouble(
                scanner,
                "Enter new price: "
        );

        int updateQuantity = InputValidator.getInt(
                scanner,
                "Enter new quantity: "
        );

        int updateMinimumStock = InputValidator.getInt(
                scanner,
                "Enter new minimum stock level: "
        );

        if (!InputValidator.isValidPrice(updatePrice)) {

            System.out.println(
                    "Price must be greater than 0."
            );

            return;
        }

        if (!InputValidator.isValidQuantity(updateQuantity)) {

            System.out.println(
                    "Quantity cannot be negative."
            );

            return;
        }

        if (!InputValidator.isValidMinimumStock(
                updateMinimumStock)) {

            System.out.println(
                    "Minimum stock cannot be negative."
            );

            return;
        }

        Product updatedProduct = new Product(
                updateId,
                updateName,
                updateCategory,
                updatePrice,
                updateQuantity,
                updateMinimumStock
        );

        productDAO.updateProduct(updatedProduct);
    }


    // ==================== DELETE PRODUCT ====================

    private static void deleteProduct(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        int deleteId = InputValidator.getInt(
                scanner,
                "Enter product ID to delete: "
        );

        productDAO.deleteProduct(deleteId);
    }


    // ==================== STOCK IN ====================

    private static void stockIn(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        int stockInId = InputValidator.getInt(
                scanner,
                "Enter product ID: "
        );

        int stockInQuantity = InputValidator.getInt(
                scanner,
                "Enter quantity to add: "
        );

        if (!InputValidator.isValidStockOperation(
                stockInQuantity)) {

            System.out.println(
                    "Stock quantity must be greater than 0."
            );

            return;
        }

        productDAO.stockIn(
                stockInId,
                stockInQuantity
        );
    }


    // ==================== STOCK OUT ====================

    private static void stockOut(
            Scanner scanner,
            ProductDAO productDAO
    ) {

        int stockOutId = InputValidator.getInt(
                scanner,
                "Enter product ID: "
        );

        int stockOutQuantity = InputValidator.getInt(
                scanner,
                "Enter quantity to remove: "
        );

        if (!InputValidator.isValidStockOperation(
                stockOutQuantity)) {

            System.out.println(
                    "Stock quantity must be greater than 0."
            );

            return;
        }

        productDAO.stockOut(
                stockOutId,
                stockOutQuantity
        );
    }
}