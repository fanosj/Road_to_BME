package GameSystem;


import Objects.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameModel {

    public final int tileSize = 100;
    public final int maxScreenCol = 15;
    public final int maxScreenRow = 8;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;
    private int globalOffsetY = 0;
    public boolean jump = false;
    public boolean scrollDown = false;
    private List<GameObject> gameObjects = new ArrayList<>();
    private List<Road> roads = new ArrayList<>();
    private Player player;
    private List<BufferedImage> images = new ArrayList<>();
    private int score = 0;
    private String difficulty = "Easy";
    private Random random = new Random();
    public GameModel(List<BufferedImage> images) {
        this.score = 0;
        this.images = images;
        player = new Player(7 * tileSize, 5 * tileSize, tileSize, images.subList(0, 4));
        for (int i = -2; i < maxScreenRow + 2; i++) {
            if (i >= 4) {
                createSafeLane(i * tileSize);
            } else {
                generateRandomLane(i * tileSize);
            }
        }
    }
    public void setDifficulty(String diff) {
        this.difficulty = diff;
    }

    public String getDifficulty() {
        return difficulty;
    }
    private void generateRandomLane(int y) {
        int safeChance = 10;
        if (difficulty.equals("Hard")) {
            safeChance = 10;
        } else if (difficulty.equals("Medium")) {
            safeChance = 20;
        } else {
            safeChance = 30;
        }
        int chance = random.nextInt(100);
        if (random.nextInt(100) < 10) {
            int coinX = random.nextInt(maxScreenCol) * tileSize;
            BufferedImage coinImg = images.get(18);
            gameObjects.add(new Coin(coinX, y, tileSize, tileSize, coinImg));
        }

        if (chance < safeChance) {
            createSafeLane(y);
        }
        else if (chance < 60) {
            createCarLane(y);
        }
        else if( chance < 80) {
            createTramLane(y);
        }
        else {
            createPedastrianLane(y);
        }
    }

    private void createCarLane(int y) {
        BufferedImage roadImg = images.get(9);
        roads.add(new Road(roadImg, 0, y));
        roads.add(new Road(roadImg, 8 * tileSize, y));
        boolean directionRight = random.nextBoolean();
        boolean isBlueCar = random.nextBoolean();
        int minSpeed = 8;
        int maxSpeedPlus = 8;
        switch (difficulty) {
            case "Medium": minSpeed = 6; maxSpeedPlus = 3; break;
            case "Hard": minSpeed = 9; maxSpeedPlus = 3; break;
            case "Easy": default: minSpeed = 3; maxSpeedPlus = 3; break;
        }

        int speed = minSpeed + random.nextInt(maxSpeedPlus);
        if (!directionRight) speed *= -1;

        int startX = directionRight ? -tileSize : screenWidth;
        BufferedImage carImg;
        if(directionRight) {
            if(isBlueCar) {carImg = images.get(7);}
            else carImg = images.get(4);
        }
        else {
            if(isBlueCar) {carImg = images.get(6);}
            else carImg = images.get(5);
        }

        gameObjects.add(new Car(startX, y, tileSize, tileSize, speed, carImg));
    }
    private void createTramLane(int y) {
        BufferedImage roadImg = images.get(10);
        roads.add(new Road(roadImg, 0, y));
        roads.add(new Road(roadImg, 8 * tileSize, y));
        boolean directionRight = random.nextBoolean();
        int minSpeed = 8;

        switch (difficulty) {
            case "Medium": minSpeed = 13; break;
            case "Hard":   minSpeed = 18; break;
            default:        minSpeed = 8; break;
        }

        int speed = minSpeed + random.nextInt(10);
        if (!directionRight) speed *= -1;

        int startX = directionRight ? -tileSize * 2 : screenWidth;
        BufferedImage tramImg = images.get(8);

        gameObjects.add(new Tram(startX, y, tileSize * 3, tileSize, speed, tramImg));
    }
    private void createPedastrianLane(int y) {

        BufferedImage roadImg = images.get(11);
        roads.add(new Road(roadImg, 0, y));
        roads.add(new Road(roadImg, 8 * tileSize, y));

        boolean directionRight = random.nextBoolean();
        int minSpeed = 8;

        switch (difficulty) {
            case "Medium": minSpeed = 2; break;
            case "Hard":   minSpeed = 4; break;
            default:        minSpeed = 1; break;
        }

        int speed = minSpeed + random.nextInt(3);
        if (!directionRight) speed *= -1;

        int startX = directionRight ? -tileSize * 2 : screenWidth;
        boolean isPersonOne = random.nextBoolean();
        BufferedImage pedastrianImg;
        if(directionRight) {
            if(isPersonOne) {pedastrianImg = images.get(13);}
            else pedastrianImg = images.get(15);
        }
        else {
            if(isPersonOne) {pedastrianImg = images.get(14);}
            else pedastrianImg = images.get(16);
        }
        gameObjects.add(new Pedastrian(startX, y, tileSize , tileSize, speed, pedastrianImg));
    }

    private void createSafeLane(int y) {
        BufferedImage safeImg = images.get(12);

        roads.add(new Road(safeImg, 0, y));
        roads.add(new Road(safeImg, 8 * tileSize, y));
    }

    public List<GameObject> getGameObjects() { return gameObjects; }
    public Player getPlayer() { return player; }
    public List<Road> getRoads() { return roads; }
    public int getScore() { return score; }

    public void checkScrollCondition() {
        if (player.getY() < screenHeight / 2 && !jump && !scrollDown) {
            scrollDown = true;
        }
    }

    public void performScrollStep() {
        player.setSpeedY(20);
        player.move();
        for (GameObject go : gameObjects) {
            go.cameraMove(tileSize / 5);
        }
        for (Road road : roads) {
            road.moveDown(tileSize / 5);
        }
        score += tileSize / 5;
    }
    public boolean isPlayerOutOfScreen() {
        return player.getY()  > screenHeight ;
    }
    public void deleteIfOutOfScreen() {
        gameObjects.removeIf(go -> go.getY() > screenHeight);
        roads.removeIf(r -> r.getY() > screenHeight );
    }
    private void wrapAroundObjects() {
        for (GameObject go : gameObjects) {
            if (go.getSpeed() > 0 && go.getX() > screenWidth) {
                go.setX(-go.getWidth());
            }
            else if (go.getSpeed()< 0 && go.getX() + go.getWidth() < 0) {
                go.setX(screenWidth);
            }
        }
    }

    public boolean updatePositionsAndCheckCollision() {
        boolean collision = false;
        wrapAroundObjects();
        List<GameObject> newSmokes = new ArrayList<>();
        GameObject tobeRemoved = null;
        for (GameObject go : gameObjects) {
            if (player.hasCollided(go)) {
                if(go instanceof Coin) {
                    score += 500;
                    tobeRemoved = go;
                    continue;
                }
                else collision = true;
            }
            if (go instanceof Pedastrian) {
                if (random.nextInt(100) < 2) {
                    BufferedImage smokeImg = images.get(17);

                    int smokeX = go.getX();
                    if (go.getSpeed() > 0) smokeX -= tileSize;
                    else smokeX += tileSize;
                    newSmokes.add(new Smoke(smokeX, go.getY(), tileSize, tileSize, smokeImg));
                }
            }
            go.move();
        }
        gameObjects.addAll(newSmokes);
        if(tobeRemoved != null) {
            gameObjects.remove(tobeRemoved);
        }
        return collision;
    }

    public void stopScroll() {
        scrollDown = false;
        player.setSpeedY(0);
        deleteIfOutOfScreen();
    }

    public void performJumpStep() {
        player.move();
    }

    public void stopJump() {
        player.setSpeedX(0);
        player.setSpeedY(0);
        jump = false;
    }

    public void moveWorldStep() {
        int speed = 0;
        switch (difficulty){
            case "Könnyű" : speed = 1; break;
            case "Közepes" : speed = 2; break;
            case "Nehéz" : speed = 3; break;
        }
        for (GameObject go : gameObjects) {
            go.cameraMove(speed);
        }
        for(Road road : roads) {
            road.moveDown(speed);
        }
        player.cameraMove(speed);
        score += 1;
    }
    public void tryToJump(int speedX, int speedY) {
        if (!jump && !scrollDown) {
            if(playerOutofScreen(speedX, 5* speedY)) return;
            player.setSpeedX(speedX);
            player.setSpeedY(speedY);
            jump = true;
        }
    }

    public boolean playerOutofScreen(int xoff, int yoff) {
        return player.getY() + yoff > screenHeight || player.getX() + xoff < 0 || player.getX() + tileSize + xoff > screenWidth;
    }

    public void UpdateGlobalOffsetY() {
        globalOffsetY = (globalOffsetY + 1) % tileSize;
    }

    public void playImgindex(int x){ player.setImgIndex(x); }
    public void updatePlayerImgIndex(){ player.updateImgIndex(); }

    private int GetLowestObjectY() {
        int minY = screenHeight;
        for (Road r : roads) {
            if (r.getY() < minY) {
                minY = r.getY();
            }
        }
        if (roads.isEmpty()) return -tileSize;

        return minY;
    }
    public void addIfGlobal() {
        if(globalOffsetY == 0) {
            int nextY = GetLowestObjectY() - tileSize;
            generateRandomLane(nextY);
        }
    }

    public void addIfScroll(int scrollcounter) {
        if(scrollcounter == 0) {
            int nextY = GetLowestObjectY() - tileSize;
            if (nextY > -tileSize * 2) {
                generateRandomLane(nextY );
            }
        }
    }
}