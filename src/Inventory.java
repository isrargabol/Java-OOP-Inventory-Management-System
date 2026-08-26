import java.util.ArrayList;
import java.util.List;

/**
 * Inventory.java
 * Manages the collection of products and core business logic.
 * Demonstrates: Object Collections (ArrayList), CRUD Operations, Aggregation, and Search Algorithms.
 */
public class Inventory {
    private ArrayList<Product> productList;

    // Constructor initializes the dynamic list
    public Inventory() {
        this.productList = new ArrayList<>();
    }

    // Check if a Product ID is already registered
    public boolean idExists(int id) {
        for (Product p : productList) {
            if (p.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // 1. CREATE: Add new product to inventory
    public boolean addProduct(Product product) {
        if (product == null || idExists(product.getId())) {
            return false;
        }
        productList.add(product);
        return true;
    }

    // 2. READ: Display all products in formatted table
    public void displayAllProducts() {
        System.out.println("\n================================ ALL INVENTORY PRODUCTS ================================");

        if (productList.isEmpty()) {
            System.out.println("No products found in inventory.");
            return;
        }

        System.out.printf("%-8s %-22s %-18s %-14s %-10s %-16s %-12s\n",
                "ID", "Product Name", "Category", "Unit Price", "Quantity", "Total Value", "Status");
        System.out.println("-".repeat(104));

        for (Product p : productList) {
            p.displayTableRow();
        }

        System.out.println("-".repeat(104));
        System.out.printf("Total Unique Products : %d\n", productList.size());
        System.out.printf("Total Physical Stock  : %d units\n", getTotalPhysicalStock());
        System.out.printf("Total Inventory Value : Rs. %.2f\n", getTotalInventoryValue());
    }

    // 3. READ: Search product by unique ID
    public Product searchById(int id) {
        for (Product p : productList) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // 3. READ: Search products by name (case-insensitive substring search)
    public List<Product> searchByName(String keyword) {
        List<Product> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        String lowerKeyword = keyword.trim().toLowerCase();
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(lowerKeyword)) {
                results.add(p);
            }
        }
        return results;
    }

    // 4. UPDATE: Update existing product details
    public boolean updateProduct(int id, String newName, String newCategory, double newPrice, int newQty) {
        Product p = searchById(id);
        if (p == null) {
            return false;
        }

        if (newName != null && !newName.trim().isEmpty()) {
            p.setName(newName);
        }
        if (newCategory != null && !newCategory.trim().isEmpty()) {
            p.setCategory(newCategory);
        }
        if (newPrice >= 0) {
            p.setPrice(newPrice);
        }
        if (newQty >= 0) {
            p.setQuantity(newQty);
        }
        return true;
    }

    // 5. DELETE: Remove product by ID
    public boolean deleteProduct(int id) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                productList.remove(i);
                return true;
            }
        }
        return false;
    }

    // Aggregate: Calculate grand total monetary value of all inventory
    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Product p : productList) {
            total += p.getTotalValue();
        }
        return total;
    }

    // Aggregate: Calculate sum of all physical stock items
    public int getTotalPhysicalStock() {
        int total = 0;
        for (Product p : productList) {
            total += p.getQuantity();
        }
        return total;
    }

    // Display low stock / re-order alert report
    public void displayLowStockAlerts() {
        System.out.println("\n======================== LOW STOCK ALERTS & REORDER LIST ========================");
        boolean found = false;

        for (Product p : productList) {
            if (p.getQuantity() <= 5) {
                if (!found) {
                    System.out.printf("%-8s %-22s %-18s %-10s %-12s\n",
                            "ID", "Product Name", "Category", "Quantity", "Status");
                    System.out.println("-".repeat(74));
                    found = true;
                }
                System.out.printf("%-8d %-22s %-18s %-10d %-12s\n",
                        p.getId(), p.getName(), p.getCategory(), p.getQuantity(), p.getStockStatus());
            }
        }

        if (!found) {
            System.out.println("All product stocks are healthy (no items below threshold of 5 units).");
        } else {
            System.out.println("-".repeat(74));
            System.out.println("Recommendation: Please reorder low/out-of-stock items promptly.");
        }
    }

    // Helper to get number of items
    public int getProductCount() {
        return productList.size();
    }
}