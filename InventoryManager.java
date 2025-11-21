import java.util.Arrays;

public class InventoryManager {
    private Product[] products;
    private int size;

    public InventoryManager(int capacity) {
        products = new Product[capacity];
        size = 0;
    }

    public void addProduct(Product p) throws InvalidInputException {
        if (size >= products.length)
            throw new InvalidInputException("Inventory is full. Cannot add more products.");

        if (findIndexById(p.getProductId()) != -1)
            throw new InvalidInputException("Product ID already exists.");

        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                products[i] = p;
                size++;
                return;
            }
        }
    }

    public Product[] viewProducts() {
        return Arrays.stream(products).filter(p -> p != null).toArray(Product[]::new);
    }

    public void updateProduct(int productId, Double newPrice, Integer newQty)
            throws ProductNotFoundException, InvalidInputException {

        int index = findIndexById(productId);
        if (index == -1)
            throw new ProductNotFoundException("Product not found.");

        Product p = products[index];

        if (newPrice != null) {
            if (newPrice < 0)
                throw new InvalidInputException("Price cannot be negative.");
            p.setPrice(newPrice);
        }

        if (newQty != null) {
            if (newQty < 0)
                throw new InvalidInputException("Quantity cannot be negative.");
            p.setQuantity(newQty);
        }
    }

    public void deleteProduct(int productId) throws ProductNotFoundException {
        int index = findIndexById(productId);
        if (index == -1)
            throw new ProductNotFoundException("Product not found.");

        products[index] = null;
        size--;
    }

    public Product searchProduct(int productId) throws ProductNotFoundException {
        int index = findIndexById(productId);
        if (index == -1)
            throw new ProductNotFoundException("Product not found.");
        return products[index];
    }

    private int findIndexById(int id) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getProductId() == id)
                return i;
        }
        return -1;
    }
}
