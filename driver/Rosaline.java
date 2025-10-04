package driver;

import kart.Kart;

public class Rosaline extends Driver {
    public Rosaline(Kart kart) {
        super(kart);
    }

    public void race() {
        System.out.print("Rosaline goes off");
        kart.drive();
    }
}
