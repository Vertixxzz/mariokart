package driver;

import kart.Kart;

public abstract class Driver {
    protected Kart kart;

    public Driver(Kart kart) {
        this.kart = kart;
    }

    public abstract void race();
}
