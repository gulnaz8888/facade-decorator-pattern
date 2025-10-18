package Decorator.decorators;
import Decorator.base.Cloth;

public class LogoDecorator extends ClothDecorator {
    private String logo;

    public LogoDecorator(Cloth cloth, String logo) {
        super(cloth);
        this.logo = logo;
    }

    @Override
    public String getDescription() {
        return cloth.getDescription() + " with " + logo + " logo";
    }

    @Override
    public double getPrice() {
        return cloth.getPrice() + 10.0;
    }
}