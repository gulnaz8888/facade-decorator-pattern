package Decorator;

import Decorator.base.BasicCloth;
import Decorator.base.Cloth;
import Decorator.decorators.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Clothing Store ===\n");

        Cloth shirt1 = new BasicCloth("T-Shirt", 15.0);
        printCloth(shirt1);

        Cloth shirt2 = new ColorDecorator(
                new BasicCloth("T-Shirt", 15.0), "blue"
        );
        printCloth(shirt2);

        Cloth shirt3 = new LogoDecorator(
                new ColorDecorator(
                        new BasicCloth("T-Shirt", 15.0), "red"
                ), "Nike"
        );
        printCloth(shirt3);

        Cloth jeans = new PocketDecorator(
                new SizeDecorator(
                        new BasicCloth("Jeans", 40.0), "32"
                )
        );
        printCloth(jeans);

        Cloth jacket = new PocketDecorator(
                new LogoDecorator(
                        new SizeDecorator(
                                new ColorDecorator(
                                        new BasicCloth("Jacket", 60.0), "black"
                                ), "L"
                        ), "Adidas"
                )
        );
        printCloth(jacket);
    }

    private static void printCloth(Cloth cloth) {
        System.out.println("Cloth: " + cloth.getDescription());
        System.out.println("Price: $" + cloth.getPrice());
        System.out.println("---");
    }
}