package Objects;

import java.awt.image.BufferedImage;

public class Car extends GameObject{
    public Car(int x, int y, int width, int height, int speed, BufferedImage img) {
        super(x, y, width, height, speed);
        this.img = img;
    }
}
