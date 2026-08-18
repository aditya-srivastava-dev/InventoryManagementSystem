package inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // ==================== ADD PRODUCT ====================

    public void addProduct(Product product) {

        String sql = "INSERT INTO products " +
                "(name, category, price, quantity, minimum_stock) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getMinimumStock());

            statement.executeUpdate();

            System.out.println("Product added successfully!");

        } catch (SQLException e) {

            System.out.println("Failed to add product.");
            e.printStackTrace();
        }
    }


    // ==================== VIEW ALL PRODUCTS ====================

    public void viewAllProducts() {

        String sql = "SELECT * FROM products";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {

            System.out.println("\n========== PRODUCT LIST ==========");

            boolean found = false;

            while (resultSet.next()) {

                found = true;
                printProduct(resultSet);
            }

            if (!found) {
                System.out.println("No products found.");
            }

        } catch (SQLException e) {

            System.out.println("Failed to retrieve products.");
            e.printStackTrace();
        }
    }


    // ==================== SEARCH PRODUCT ====================

    public void searchProductById(int id) {

        String sql = "SELECT * FROM products WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    System.out.println("\n========== PRODUCT FOUND ==========");
                    printProduct(resultSet);

                } else {

                    System.out.println(
                            "Product with ID " + id + " not found."
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Failed to search product.");
            e.printStackTrace();
        }
    }


    // ==================== CHECK PRODUCT EXISTS ====================

    public boolean productExists(int id) {

        String sql = "SELECT id FROM products WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                return resultSet.next();
            }

        } catch (SQLException e) {

            System.out.println("Failed to check product.");
            e.printStackTrace();

            return false;
        }
    }


    // ==================== UPDATE PRODUCT ====================

    public void updateProduct(Product product) {

        String sql = "UPDATE products " +
                "SET name = ?, category = ?, price = ?, " +
                "quantity = ?, minimum_stock = ? " +
                "WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getMinimumStock());
            statement.setInt(6, product.getId());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println("Product updated successfully!");

            } else {

                System.out.println(
                        "Product with ID " +
                                product.getId() +
                                " not found."
                );
            }

        } catch (SQLException e) {

            System.out.println("Failed to update product.");
            e.printStackTrace();
        }
    }


    // ==================== DELETE PRODUCT ====================

    public void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {

                System.out.println("Product deleted successfully!");

            } else {

                System.out.println(
                        "Product with ID " + id + " not found."
                );
            }

        } catch (SQLException e) {

            System.out.println("Failed to delete product.");
            e.printStackTrace();
        }
    }


    // ==================== STOCK IN ====================

    public void stockIn(int id, int quantity) {

        if (quantity <= 0) {

            System.out.println(
                    "Stock quantity must be greater than 0."
            );

            return;
        }

        String sql =
                "UPDATE products " +
                        "SET quantity = quantity + ? " +
                        "WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, quantity);
            statement.setInt(2, id);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println("Stock added successfully!");

            } else {

                System.out.println(
                        "Product with ID " + id + " not found."
                );
            }

        } catch (SQLException e) {

            System.out.println("Failed to add stock.");
            e.printStackTrace();
        }
    }


    // ==================== STOCK OUT ====================

    public void stockOut(int id, int quantity) {

        if (quantity <= 0) {

            System.out.println(
                    "Stock quantity must be greater than 0."
            );

            return;
        }

        String checkSql =
                "SELECT quantity FROM products WHERE id = ?";

        String updateSql =
                "UPDATE products " +
                        "SET quantity = quantity - ? " +
                        "WHERE id = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement checkStatement =
                        connection.prepareStatement(checkSql)
        ) {

            checkStatement.setInt(1, id);

            try (ResultSet resultSet = checkStatement.executeQuery()) {

                if (!resultSet.next()) {

                    System.out.println(
                            "Product with ID " + id + " not found."
                    );

                    return;
                }

                int currentQuantity =
                        resultSet.getInt("quantity");

                if (quantity > currentQuantity) {

                    System.out.println(
                            "Insufficient stock. Available stock: "
                                    + currentQuantity
                    );

                    return;
                }
            }

            try (
                    PreparedStatement updateStatement =
                            connection.prepareStatement(updateSql)
            ) {

                updateStatement.setInt(1, quantity);
                updateStatement.setInt(2, id);

                updateStatement.executeUpdate();

                System.out.println("Stock removed successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Failed to remove stock.");
            e.printStackTrace();
        }
    }


    // ==================== LOW STOCK PRODUCTS ====================

    public void viewLowStockProducts() {

        String sql =
                "SELECT * FROM products " +
                        "WHERE quantity <= minimum_stock";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {

            System.out.println(
                    "\n========== LOW STOCK PRODUCTS =========="
            );

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                System.out.println(
                        "ID: " + resultSet.getInt("id") +
                                " | Name: " + resultSet.getString("name") +
                                " | Category: " + resultSet.getString("category") +
                                " | Quantity: " + resultSet.getInt("quantity") +
                                " | Minimum Stock: " +
                                resultSet.getInt("minimum_stock")
                );
            }

            if (!found) {
                System.out.println("No low-stock products found.");
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to retrieve low-stock products."
            );

            e.printStackTrace();
        }
    }


    // ==================== GET CATEGORIES ====================

    public List<String> getCategories() {

        String sql =
                "SELECT DISTINCT category " +
                        "FROM products " +
                        "ORDER BY category";

        List<String> categories = new ArrayList<>();

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                categories.add(
                        resultSet.getString("category")
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to retrieve categories."
            );

            e.printStackTrace();
        }

        return categories;
    }


    // ==================== VIEW BY CATEGORY ====================

    public void viewProductsByCategory(String category) {

        String sql =
                "SELECT * FROM products " +
                        "WHERE LOWER(category) = LOWER(?)";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, category);

            try (ResultSet resultSet = statement.executeQuery()) {

                System.out.println(
                        "\n========== " +
                                category.toUpperCase() +
                                " PRODUCTS =========="
                );

                boolean found = false;

                while (resultSet.next()) {

                    found = true;

                    printProduct(resultSet);
                }

                if (!found) {

                    System.out.println(
                            "No products found in this category."
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Failed to retrieve products."
            );

            e.printStackTrace();
        }
    }


    // ==================== DISPLAY PRODUCT ====================

    private void printProduct(ResultSet resultSet)
            throws SQLException {

        System.out.println(
                "ID: " + resultSet.getInt("id") +
                        " | Name: " + resultSet.getString("name") +
                        " | Category: " + resultSet.getString("category") +
                        " | Price: " + resultSet.getDouble("price") +
                        " | Quantity: " + resultSet.getInt("quantity")
        );
    }
}