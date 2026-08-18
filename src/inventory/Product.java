package inventory;

public class Product {

    // ==================== FIELDS ====================

    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private int minimumStock;


    // ==================== CONSTRUCTORS ====================

    // Constructor for a new product
    public Product(
            String name,
            String category,
            double price,
            int quantity,
            int minimumStock
    ) {

        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minimumStock = minimumStock;
    }


    // Constructor for an existing product
    public Product(
            int id,
            String name,
            String category,
            double price,
            int quantity,
            int minimumStock
    ) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minimumStock = minimumStock;
    }


    // ==================== GETTERS & SETTERS ====================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public int getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }
}