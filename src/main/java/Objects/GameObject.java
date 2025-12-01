package Objects;

import java.awt.image.BufferedImage;

public class GameObject {
    int x;
    int y;
    int width;
    int height;
    int speed;
    BufferedImage img;
    public GameObject(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }
    public BufferedImage getImg() {return img;}
    public int getX() {return x;}
    public int getY() {return y;}
    public void move(){x += speed;}
    public void cameraMove(int offset) {
        y += offset;
    }
    public int getSpeed() {return speed;}
    public int getWidth() {return width;}
    public int getHeight() {return height;}
    public void setX(int x) {this.x = x;}
    public void setY(int y) {this.y = y;}
}
