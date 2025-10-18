package Decorator.decorators;
import Decorator.base.Cloth;

public class SizeDecorator extends ClothDecorator {
    private String size;

    public SizeDecorator(Cloth cloth, String size) {
        super(cloth);
        this.size = size;
    }

    @Override
    public String getDescription() {
        return cloth.getDescription() + " (size: " + size + ")";
    }

    @Override
    public double getPrice() {
        return cloth.getPrice() + 3.0;
    }
}