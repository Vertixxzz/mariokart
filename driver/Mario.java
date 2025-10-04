package driver;

import kart.Kart;

public class Mario extends Driver {
    public Mario(Kart kart) {
        super(kart);
    }

    public void race() {
        System.out.print("Mario starts");
        kart.drive();
    }
}
