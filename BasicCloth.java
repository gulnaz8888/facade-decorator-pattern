package Decorator.base;

public class BasicCloth implements Cloth {
    private String name;
    private double price;

    public BasicCloth(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }
}