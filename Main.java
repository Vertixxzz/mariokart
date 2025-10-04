import kart.*;
import driver.*;

public class Main {
    public static void main(String[] args) {
        Kart standard = new StandartKart();
        Kart speed = new FastKart();

        Driver mario = new Mario(standard);
        Driver rosaline = new Rosaline(speed);

        mario.race();
        rosaline.race();
    }
}
