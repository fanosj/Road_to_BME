package Objects;

import java.awt.image.BufferedImage;

public class Player {
    int x;
    int y;
    int tileSize;
    int speedX = 0;
    int speedY = 0;
    BufferedImage img;
    public Player(int x, int y, int tileSize, BufferedImage img){
        this.x = x;
        this.y = y;
        this.tileSize = tileSize;
        this.img = img;
    }
    public void move(){
        x += speedX;
        y += speedY;
    }
    public BufferedImage getImg(){return img;}
    public int getX(){return x;}
    public int getY(){return y;}
    public boolean hasCollided(GameObject obj){
        return y == obj.getY() && Math.abs(x - obj.getX()) < 78;
    }
    public void cameraMove() {
        y += 1;
    }
    public void setSpeedX(int speedX) {this.speedX = speedX;}
    public void setSpeedY(int speedY) {this.speedY = speedY;}
    public boolean isOutOfBounds(int panelWidth, int offSet){
        return x  + offSet < 0 || x + tileSize + offSet >= panelWidth;
    }
}
