package Decorator.decorators;

import Decorator.base.Cloth;

public abstract class ClothDecorator implements Cloth {
    protected Cloth cloth;

    public ClothDecorator(Cloth cloth) {
        this.cloth = cloth;
    }

    @Override
    public String getDescription() {
        return cloth.getDescription();
    }

    @Override
    public double getPrice() {
        return cloth.getPrice();
    }
}