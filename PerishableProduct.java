import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PerishableProduct extends Product {
    private LocalDate expiryDate;

    public PerishableProduct() {}

    public PerishableProduct(int productId, String productName, double price, int quantity, LocalDate expiryDate) {
        super(productId, productName, price, quantity);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    @Override
    public void displayProductInfo() {
        DateTimeFormatter f = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.printf("ID: %d | Name: %s | Price: %.2f | Qty: %d | Expiry: %s%n",
                getProductId(), getProductName(), getPrice(), getQuantity(),
                expiryDate == null ? "N/A" : expiryDate.format(f));
    }
}
