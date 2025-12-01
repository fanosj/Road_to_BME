package GameSystem;

import Objects.Car;
import Objects.GameObject;
import Objects.Player;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class GameModel {

    public final int tileSize = 100;
    public final int maxScreenCol = 15;
    public final int maxScreenRow = 8 ;
    public final int screenWidth = tileSize * maxScreenCol ;
    public final int screenHeight = tileSize * maxScreenRow ;
    private int  golbalOffsetY = 0;
    public boolean jump = false;
    public boolean scrollDown = false;
    private List<GameObject> gameObjects = new ArrayList<>();
    private Player player;
    private List<BufferedImage> images = new ArrayList<>();
    private int score = 0;

    public GameModel(List<BufferedImage> images) {
        this.score = 0;
        this.images = images;
        gameObjects.add(new Car(0 * tileSize, 0 * tileSize, tileSize, tileSize, 1, images.get(4)));
        gameObjects.add(new Car(0 * tileSize, 1 * tileSize, tileSize, tileSize, 2, images.get(4)));
        gameObjects.add(new Car(0 * tileSize, 2 * tileSize, tileSize, tileSize, 3, images.get(4)));
        player = new Player(5 * tileSize, 5 * tileSize, tileSize, images.subList(0,4));
    }

    public List<GameObject> getGameObjects() {
        return gameObjects;
    }

    public Player getPlayer() {
        return player;
    }

    public void checkScrollCondition() {
        if (player.getY() < screenHeight / 4 && !jump && !scrollDown) {
            scrollDown = true;
        }
    }
    public int getScore() {return score;}

    public void performScrollStep() {
        player.setSpeedY(20);
        player.move();
        for (GameObject go : gameObjects) {
            go.cameraMove(tileSize / 5);
        }
        score += tileSize / 5;
    }

    public void deleteIfOutOfScreen() {
        gameObjects.removeIf(go -> go.getY() > screenHeight);
    }

    public boolean playerOutofScreen(int xoff, int yoff) {
        return player.getY() + yoff > screenHeight ||player.getX() + xoff < 0 || player.getX()  + tileSize + xoff > screenWidth;
    }

    public void stopScroll() {
        scrollDown = false;
        player.setSpeedY(0);
    }

    // Végrehajt egy lépést az ugrásban
    public void performJumpStep() {
        player.move();
    }

    public synchronized void addNewObject(int x, int y) {
        gameObjects.add(new Car(x, y , tileSize, tileSize, 1, images.get(4)));
    }

    public void stopJump() {
        player.setSpeedX(0);
        player.setSpeedY(0);
        jump = false;
    }

    public boolean updatePositionsAndCheckCollision() {
        boolean collision = false;
        for (GameObject go : gameObjects) {
            if (player.hasCollided(go)) collision = true;
            if(go.getY() + tileSize > 0) go.move();
        }
        return collision;
    }

    public void moveWorldStep() {
        for (GameObject go : gameObjects) {
            go.cameraMove(1);
        }
        player.cameraMove();
        score += 1;
    }

    // Input parancs feldolgozása
    public void tryToJump(int speedX, int speedY) {
        if (!jump && !scrollDown) {
            if(playerOutofScreen(speedX, 5* speedY)) return;
            player.setSpeedX(speedX);
            player.setSpeedY(speedY);
            jump = true;
        }
    }
    public void UpdateGlobalOffsetY() {
        golbalOffsetY = (golbalOffsetY + 1) % tileSize;
    }
    public void playImgindex(int x){
        player.setImgIndex(x);
    }
    public void updatePlayerImgIndex(){
        player.updateImgIndex();
    }
    private int GetLowestObjectY() {
        int lowestY = 0;
        for (GameObject go : gameObjects) {
            if (go.getY() < lowestY) {
                lowestY = go.getY();
            }
        }
        return lowestY;
    }
    public synchronized void addIfGlobal() {
        if(golbalOffsetY == 0) {
            addNewObject(0, GetLowestObjectY() - tileSize);
        }
    }
    public synchronized void addIfScroll(int scrollcounter) {
        if(scrollcounter == 0) {
            if(GetLowestObjectY() <= -100) {}
            addNewObject(0, GetLowestObjectY() - tileSize);
        }
    }

}