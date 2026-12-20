package Objects;

import java.awt.image.BufferedImage;

public class Road {
    BufferedImage img;
    int x;
    int y;
    public Road(BufferedImage img, int x, int y) {
        this.img = img;
        this.x = x;
        this.y = y;
    }
    public BufferedImage getImg() {return img;}
    public int getX() {return x;}
    public int getY() {return y;}
    public void moveDown(int speed) {
        y += speed;
    }
}
