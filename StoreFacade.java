package Facade.facade;

import Facade.components.Product;
import Facade.components.Storage;
import Facade.components.Logger;

public class StoreFacade {
    private final Storage storage = new Storage();
    private final Logger logger = new Logger();

    public void addProduct(String name, double cost, String type) {
        System.out.println("\n=== Adding new product ===");
        if (storage.findByName(name) != null) {
            System.out.println("Product with this name already exists!");
        } else {
            Product product = new Product(name, cost, type);
            storage.save(product);
            logger.log("New product added: " + name);
        }
    }

    public void findProduct(String name) {
        System.out.println("\n=== Finding product ===");
        Product product = storage.findByName(name);
        if (product == null) {
            System.out.println("No product found with this name.");
        } else {
            System.out.println("Found: " + product.name() + " - $" + product.cost() + " (" + product.type() + ")");
            logger.log("Product found: " + name);
        }
    }

    public void removeProduct(String name) {
        System.out.println("\n=== Removing product ===");
        Product product = storage.findByName(name);
        if (product == null) {
            System.out.println("No product found with this name.");
        } else {
            storage.delete(name);
            logger.log("Product removed: " + name);
        }
    }

    public void showAllProducts() {
        storage.showAll();
    }
}