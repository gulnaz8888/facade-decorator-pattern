package Decorator.decorators;
import Decorator.base.Cloth;

public class ColorDecorator extends ClothDecorator {
    private String color;

    public ColorDecorator(Cloth cloth, String color) {
        super(cloth);
        this.color = color;
    }

    @Override
    public String getDescription() {
        return cloth.getDescription() + " in " + color;
    }

    @Override
    public double getPrice() {
        return cloth.getPrice() + 5.0;
    }
}