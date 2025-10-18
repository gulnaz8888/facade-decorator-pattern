package Decorator.decorators;
import Decorator.base.Cloth;

public class PocketDecorator extends ClothDecorator {
    public PocketDecorator(Cloth cloth) {
        super(cloth);
    }

    @Override
    public String getDescription() {
        return cloth.getDescription() + " with extra pocket";
    }

    @Override
    public double getPrice() {
        return cloth.getPrice() + 7.0;
    }
}