package Objects;

import java.awt.image.BufferedImage;
import java.util.List;

public class Player {
    int x;
    int y;
    int tileSize;
    int currentImgIndex = 0;
    int speedX = 0;
    int speedY = 0;
    List<BufferedImage> images;
    public Player(int x, int y, int tileSize, List<BufferedImage> images){
        this.x = x;
        this.y = y;
        this.tileSize = tileSize;
        this.images = images;
    }
    public void move(){
        x += speedX;
        y += speedY;
    }
    public void updateImgIndex(){
        if((currentImgIndex + 1) % 4 == 0) {
            currentImgIndex-= 3;
        }
        else currentImgIndex++;
    }
    public void setImgIndex(int index){
        currentImgIndex = 0;
    }
    public BufferedImage getImg(){return images.get(currentImgIndex);}
    public int getX(){return x;}
    public int getY(){return y;}
    public boolean hasCollided(GameObject obj){return y == obj.getY() && Math.abs(x + 27 - (obj.getX() + obj.getWidth()/2) )< 23 + obj.getWidth() / 2;}
    public void cameraMove(int x) {
        y += x;
    }
    public void setSpeedX(int speedX) {this.speedX = speedX;}
    public void setSpeedY(int speedY) {this.speedY = speedY;}
}
