package Objects;

import java.awt.image.BufferedImage;

public class Coin extends GameObject {
    public Coin(int x, int y, int width, int height, BufferedImage img) {
        super(x, y, width, height, 0);
        this.img = img;
    }
}