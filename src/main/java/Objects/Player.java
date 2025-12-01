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
        switch(index){
            case 0 -> currentImgIndex = 0;
            case 1 -> currentImgIndex = 0;
            case 2 -> currentImgIndex = 0;
            case 3 -> currentImgIndex = 0;
        }
    }
    public BufferedImage getImg(){return images.get(currentImgIndex);}
    public int getX(){return x;}
    public int getY(){return y;}
    public boolean hasCollided(GameObject obj){return y == obj.getY() && Math.abs(x - obj.getX()) < 78;
    }
    public void cameraMove() {
        y += 1;
    }
    public void setSpeedX(int speedX) {this.speedX = speedX;}
    public void setSpeedY(int speedY) {this.speedY = speedY;}
}
