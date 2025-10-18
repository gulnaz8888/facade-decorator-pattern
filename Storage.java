package Facade.components;
import java.util.*;

public class Storage {
    private final List<Product> products = new ArrayList<>();

    public void save(Product product) {
        products.add(product);
        System.out.println("Product saved: " + product.name());
    }

    public void delete(String name) {
        products.removeIf(p -> p.name().equalsIgnoreCase(name));
        System.out.println("Product deleted: " + name);
    }

    public Product findByName(String name) {
        for (Product product : products) {
            if (product.name().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public void showAll() {
        System.out.println("\n--- All products in storage ---");
        if (products.isEmpty()) {
            System.out.println("No products found.");
        } else {
            for (Product product : products) {
                System.out.println(product.name() + " - $" + product.cost() + " (" + product.type() + ")");
            }
        }
        System.out.println("---------------------------------\n");
    }
}