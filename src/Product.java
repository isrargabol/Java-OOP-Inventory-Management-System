/**
 * Product.java
 * Represents an individual inventory product entity.
 * Demonstrates: Encapsulation, Data Hiding, Constructors, and Getters/Setters.
 */
public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    // Default Constructor
    public Product() {
        this.id = 0;
        this.name = "";
        this.category = "";
        this.price = 0.0;
        this.quantity = 0;
    }

    // Parameterized Constructor
    public Product(int id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters (Accessors)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters (Mutators with Encapsulation)
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public void setCategory(String category) {
        if (category != null && !category.trim().isEmpty()) {
            this.category = category.trim();
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    // Calculate total monetary value of current stock for this product
    public double getTotalValue() {
        return this.price * this.quantity;
    }

    // Determine inventory stock health status
    public String getStockStatus() {
        if (this.quantity <= 0) {
            return "Out of Stock";
        } else if (this.quantity <= 5) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    // Display formatted detailed product card
    public void displayDetails() {
        System.out.println("\n---------------------------------------------");
        System.out.println("Product ID   : " + this.id);
        System.out.println("Name         : " + this.name);
        System.out.println("Category     : " + this.category);
        System.out.printf("Unit Price   : Rs. %.2f\n", this.price);
        System.out.println("Stock Qty    : " + this.quantity + " units");
        System.out.printf("Total Value  : Rs. %.2f\n", getTotalValue());
        System.out.println("Stock Status : " + getStockStatus());
        System.out.println("---------------------------------------------");
    }

    // Display formatted row for tabular reporting
    public void displayTableRow() {
        System.out.printf("%-8d %-22s %-18s Rs. %-10.2f %-10d Rs. %-12.2f %-12s\n",
                this.id,
                this.name,
                this.category,
                this.price,
                this.quantity,
                getTotalValue(),
                getStockStatus());
    }

    @Override
    public String toString() {
        return "Product[ID=" + id + ", Name=" + name + ", Category=" + category +
                ", Price=" + price + ", Quantity=" + quantity + "]";
    }
}