import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 * Application entry point and interactive console UI for the Inventory Management System.
 * Demonstrates: Control flow, Scanner input validation, Menu-driven interface, and Exception Handling.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();

    public static void main(String[] args) {
        // Pre-populate sample educational catalog data
        loadSampleData();

        int choice = 0;
        do {
            displayMenu();
            choice = readIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    handleAddProduct();
                    break;
                case 2:
                    inventory.displayAllProducts();
                    break;
                case 3:
                    handleSearchProduct();
                    break;
                case 4:
                    handleUpdateProduct();
                    break;
                case 5:
                    handleDeleteProduct();
                    break;
                case 6:
                    inventory.displayLowStockAlerts();
                    break;
                case 7:
                    handleInventorySummary();
                    break;
                case 8:
                    System.out.println("\nThank you for using Java Inventory Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 8.");
            }

        } while (choice != 8);

        scanner.close();
    }

    // Displays the ASCII main menu
    private static void displayMenu() {
        System.out.println("\n=============================================");
        System.out.println("     JAVA INVENTORY MANAGEMENT SYSTEM");
        System.out.println("=============================================");
        System.out.println("1. Add New Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product Details");
        System.out.println("5. Delete Product");
        System.out.println("6. Low Stock Alerts");
        System.out.println("7. Inventory Summary Metrics");
        System.out.println("8. Exit");
        System.out.println("=============================================");
    }

    // Handles adding a new product
    private static void handleAddProduct() {
        System.out.println("\n========== ADD NEW PRODUCT ==========");

        int id = readIntInput("Enter Product ID: ");
        if (id <= 0) {
            System.out.println("Error: Product ID must be a positive integer.");
            return;
        }

        if (inventory.idExists(id)) {
            System.out.println("Error: Product with ID " + id + " already exists in inventory.");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Product name cannot be empty.");
            return;
        }

        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) {
            System.out.println("Error: Category cannot be empty.");
            return;
        }

        double price = readDoubleInput("Enter Unit Price (Rs.): ");
        if (price < 0) {
            System.out.println("Error: Price cannot be negative.");
            return;
        }

        int quantity = readIntInput("Enter Stock Quantity: ");
        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative.");
            return;
        }

        Product product = new Product(id, name, category, price, quantity);
        if (inventory.addProduct(product)) {
            System.out.println("\nProduct added successfully!");
            product.displayDetails();
        } else {
            System.out.println("Failed to add product.");
        }
    }

    // Handles searching for products
    private static void handleSearchProduct() {
        System.out.println("\n========== SEARCH PRODUCT ==========");
        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");
        int searchChoice = readIntInput("Enter your choice (1-2): ");

        if (searchChoice == 1) {
            int id = readIntInput("Enter Product ID to search: ");
            Product product = inventory.searchById(id);
            if (product != null) {
                System.out.println("\nProduct Found:");
                product.displayDetails();
            } else {
                System.out.println("No product found with ID: " + id);
            }
        } else if (searchChoice == 2) {
            System.out.print("Enter Product Name/Keyword: ");
            String keyword = scanner.nextLine().trim();
            if (keyword.isEmpty()) {
                System.out.println("Error: Search keyword cannot be empty.");
                return;
            }
            List<Product> results = inventory.searchByName(keyword);

            if (results.isEmpty()) {
                System.out.println("No products found matching: \"" + keyword + "\"");
            } else {
                System.out.println("\nMatching Products Found (" + results.size() + "):");
                for (Product p : results) {
                    p.displayDetails();
                }
            }
        } else {
            System.out.println("Invalid search choice.");
        }
    }

    // Handles updating product details
    private static void handleUpdateProduct() {
        System.out.println("\n========== UPDATE PRODUCT DETAILS ==========");
        int id = readIntInput("Enter Product ID to update: ");

        Product product = inventory.searchById(id);
        if (product == null) {
            System.out.println("Error: Product with ID " + id + " does not exist.");
            return;
        }

        System.out.println("\nCurrent Product Details:");
        product.displayDetails();

        System.out.print("Enter New Name (press Enter to keep current): ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter New Category (press Enter to keep current): ");
        String category = scanner.nextLine().trim();

        System.out.print("Enter New Price in Rs. (press Enter to keep current): ");
        String priceInput = scanner.nextLine().trim();
        double price = -1;
        if (!priceInput.isEmpty()) {
            try {
                price = Double.parseDouble(priceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format. Price kept unchanged.");
            }
        }

        System.out.print("Enter New Quantity (press Enter to keep current): ");
        String qtyInput = scanner.nextLine().trim();
        int quantity = -1;
        if (!qtyInput.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity format. Quantity kept unchanged.");
            }
        }

        inventory.updateProduct(id, name, category, price, quantity);
        System.out.println("\nProduct updated successfully!");
        product.displayDetails();
    }

    // Handles product deletion with confirmation prompt
    private static void handleDeleteProduct() {
        System.out.println("\n========== DELETE PRODUCT ==========");
        int id = readIntInput("Enter Product ID to delete: ");

        Product product = inventory.searchById(id);
        if (product == null) {
            System.out.println("Error: Product with ID " + id + " not found.");
            return;
        }

        System.out.println("\nProduct to be deleted:");
        product.displayDetails();

        System.out.print("Are you sure you want to delete this product? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            if (inventory.deleteProduct(id)) {
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Error deleting product.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    // Handles overall inventory summary statistics
    private static void handleInventorySummary() {
        System.out.println("\n====================== INVENTORY SUMMARY METRICS ======================");
        System.out.printf("Total Unique Product Lines : %d\n", inventory.getProductCount());
        System.out.printf("Total Units in Stock       : %d units\n", inventory.getTotalPhysicalStock());
        System.out.printf("Total Inventory Valuation  : Rs. %.2f\n", inventory.getTotalInventoryValue());
        System.out.println("=======================================================================");
    }

    // Robust Integer Input Reader
    private static int readIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid whole number.");
            }
        }
    }

    // Robust Double Input Reader
    private static double readDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    // Populates initial sample data for demonstration
    private static void loadSampleData() {
        inventory.addProduct(new Product(101, "Mechanical Keyboard", "Peripherals", 4500.00, 15));
        inventory.addProduct(new Product(102, "Gaming Mouse", "Peripherals", 2200.00, 24));
        inventory.addProduct(new Product(103, "24-inch IPS Monitor", "Displays", 28500.00, 4));
        inventory.addProduct(new Product(104, "USB-C Hub 7-in-1", "Accessories", 3800.00, 0));
        inventory.addProduct(new Product(105, "External SSD 1TB", "Storage", 16500.00, 8));
    }
}