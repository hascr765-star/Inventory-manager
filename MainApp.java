import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MainApp {
    private static InventoryManager manager = new InventoryManager(50);
    private static Scanner sc = new Scanner(System.in);
    private static DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {

        while (true) {
            System.out.println("====== Inventory Management System ======");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": addProductMenu(); break;
                case "2": viewProducts(); break;
                case "3": updateProductMenu(); break;
                case "4": deleteProductMenu(); break;
                case "5": searchProductMenu(); break;
                case "6": System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void addProductMenu() {
        try {
            System.out.println("1. Normal Product");
            System.out.println("2. Perishable Product");
            System.out.print("Choose type: ");
            int type = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Product ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            if (type == 1) {
                manager.addProduct(new Product(id, name, price, qty));
                System.out.println("Product added successfully.");
            } else if (type == 2) {
                System.out.print("Enter Expiry Date (YYYY-MM-DD): ");
                LocalDate exp = LocalDate.parse(sc.nextLine(), formatter);
                manager.addProduct(new PerishableProduct(id, name, price, qty, exp));
                System.out.println("Perishable product added successfully.");
            } else {
                System.out.println("Invalid product type.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please try again.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewProducts() {
        Product[] list = manager.viewProducts();
        if (list.length == 0) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : list) {
            p.displayProductInfo();
        }
    }

    private static void updateProductMenu() {
        try {
            System.out.print("Enter Product ID to update: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("New Price (leave empty to skip): ");
            String priceInput = sc.nextLine();
            Double newPrice = priceInput.isEmpty() ? null : Double.parseDouble(priceInput);

            System.out.print("New Quantity (leave empty to skip): ");
            String qtyInput = sc.nextLine();
            Integer newQty = qtyInput.isEmpty() ? null : Integer.parseInt(qtyInput);

            manager.updateProduct(id, newPrice, newQty);
            System.out.println("Product updated successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (ProductNotFoundException | InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deleteProductMenu() {
        try {
            System.out.print("Enter Product ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());

            manager.deleteProduct(id);
            System.out.println("Product deleted successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchProductMenu() {
        try {
            System.out.print("Enter Product ID to search: ");
            int id = Integer.parseInt(sc.nextLine());

            Product p = manager.searchProduct(id);
            p.displayProductInfo();

        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
