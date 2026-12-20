package Objects;

import java.awt.image.BufferedImage;

public class Smoke extends GameObject {
    public Smoke(int x, int y, int width, int height, BufferedImage img) {
        super(x, y, width, height, 0);
        this.img = img;
    }
}