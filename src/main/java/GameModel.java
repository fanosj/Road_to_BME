import Objects.Car;
import Objects.GameObject;
import Objects.Player;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class GameModel {

    public final int tileSize = 100;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    // Az állapot változók publikusak (vagy getter/setter), hogy a GameLoop könnyen elérje őket
    public boolean jump = false;
    public boolean scrollDown = false;
    private List<GameObject> gameObjects = new ArrayList<>();
    private Player player;

    public GameModel(BufferedImage carImg, BufferedImage playerImg) {
        gameObjects.add(new Car(0 * tileSize, 0 * tileSize, tileSize, tileSize, 1, carImg));
        gameObjects.add(new Car(0 * tileSize, 1 * tileSize, tileSize, tileSize, 2, carImg));
        gameObjects.add(new Car(0 * tileSize, 2 * tileSize, tileSize, tileSize, 3, carImg));
        player = new Player(5 * tileSize, 5 * tileSize, tileSize, playerImg);
    }

    public List<GameObject> getGameObjects() {
        return gameObjects;
    }

    public Player getPlayer() {
        return player;
    }

    // --- Tisztán logikai metódusok (időzítés nélkül) ---

    // Ellenőrzi, hogy kell-e görgetni a pályát
    public void checkScrollCondition() {
        if (player.getY() < screenHeight / 4 && !jump && !scrollDown) {
            scrollDown = true;
        }
    }

    // Végrehajt egy lépést a pálya görgetésben
    public void performScrollStep() {
        player.setSpeedY(20);
        player.move();
        for (GameObject go : gameObjects) {
            go.cameraMove(tileSize / 5);
        }
    }

    public void stopScroll() {
        scrollDown = false;
        player.setSpeedY(0);
    }

    // Végrehajt egy lépést az ugrásban
    public void performJumpStep() {
        player.move();
    }

    public void stopJump() {
        player.setSpeedX(0);
        player.setSpeedY(0);
        jump = false;
    }

    // Ütközésvizsgálat és autók mozgatása
    public boolean updatePositionsAndCheckCollision() {
        boolean collision = false;
        for (GameObject go : gameObjects) {
            if (player.hasCollided(go)) collision = true;
            go.move();
        }
        return collision;
    }

    // Pálya "léptetése" (a régi counter == 10 logika)
    public void moveWorldStep() {
        for (GameObject go : gameObjects) {
            go.cameraMove(1);
        }
        player.cameraMove();
    }

    // Input parancs feldolgozása
    public void tryToJump(int speedX, int speedY) {
        if (!jump && !scrollDown) {
            if (speedX < 0 && player.isOutOfBounds(screenWidth, -100)) return;
            if (speedX > 0 && player.isOutOfBounds(screenWidth, 100)) return;

            player.setSpeedX(speedX);
            player.setSpeedY(speedY);
            jump = true;
        }
    }
}