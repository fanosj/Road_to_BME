package GameSystem;


import Objects.*; // Fontos: a Tram, Car, stb. miatt
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random; // Kell a véletlenszám-generáláshoz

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
    private String difficulty = "Könnyű";

    // Véletlenszám generátor
    private Random random = new Random();

    public GameModel(List<BufferedImage> images) {
        this.score = 0;
        this.images = images;

        // Kezdőállapot: A játékos a 4. sorban áll, alatta legyen biztonságos járda
        // A képernyő feltöltése kezdeti elemekkel (fentről lefelé építkezve vagy fordítva)
        // Most egyszerűsítve csak a játékost hozzuk létre, a többit a loop generálja majd
        player = new Player(7 * tileSize, 5 * tileSize, tileSize, images.subList(0, 4));

        // Kezdeti utak generálása (hogy ne legyen üres a képernyő indításkor)
        for (int i = -2; i < maxScreenRow + 2; i++) {
            // A kezdeti képernyő alja legyen biztonságos, felette jöhetnek random dolgok
            if (i >= 4) {
                createSafeLane(i * tileSize);
            } else {
                generateRandomLane(i * tileSize);
            }
        }
    }

    // --- ÚJ LOGIKA: Véletlenszerű sáv generálása ---

    /**
     * Eldönti, milyen típusú sáv legyen a következő (y pozícióban).
     */

    public synchronized void setDifficulty(String diff) {
        this.difficulty = diff;
        System.out.println("Nehézség átállítva: " + diff);
    }

    public String getDifficulty() {
        return difficulty;
    }

    // --- GENERÁLÁS JAVÍTVA ---

    private synchronized void generateRandomLane(int y) {
        // Esélyek beállítása
        int safeChance = 10;
        if (difficulty.equals("Nehéz")) {
            safeChance = 10;
        } else if (difficulty.equals("Közepes")) {
            safeChance = 20;
        } else {
            safeChance = 30;
        }

        int chance = random.nextInt(100);

        if (chance < safeChance) {
            // 1. HIBA JAVÍTVA: Itt eddig üres volt a kód -> Fekete lyuk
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
        // 1. ÚT LERAKÁSA (Hogy legyen aszfalt)
        BufferedImage roadImg = images.get(9); // Feltételezzük, hogy ez az út
        roads.add(new Road(roadImg, 0, y));
        roads.add(new Road(roadImg, 8 * tileSize, y));

        // 2. AUTÓ LÉTREHOZÁSA
        boolean directionRight = random.nextBoolean();
        int minSpeed = 8;
        int maxSpeedPlus = 8;

        switch (difficulty) {
            case "Közepes": minSpeed = 6; maxSpeedPlus = 3; break;
            case "Nehéz": minSpeed = 9; maxSpeedPlus = 3; break;
            case "Könnyű": default: minSpeed = 3; maxSpeedPlus = 3; break;
        }

        int speed = minSpeed + random.nextInt(maxSpeedPlus);
        if (!directionRight) speed *= -1;

        int startX = directionRight ? -tileSize : screenWidth;
        BufferedImage carImg = images.get(4);

        gameObjects.add(new Car(startX, y, tileSize, tileSize, speed, carImg));
    }

    private void createTramLane(int y) {
        // 2. HIBA JAVÍTVA: Itt eddig nem volt út hozzáadva -> Fekete lyuk
        // A villamos alá is kell aszfalt/sín!
        BufferedImage roadImg = images.get(10);
        roads.add(new Road(roadImg, 0, y));
        roads.add(new Road(roadImg, 8 * tileSize, y));

        // VILLAMOS LÉTREHOZÁSA
        boolean directionRight = random.nextBoolean();
        int minSpeed = 8;

        switch (difficulty) {
            case "Közepes": minSpeed = 13; break;
            case "Nehéz":   minSpeed = 18; break;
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
            case "Közepes": minSpeed = 2; break;
            case "Nehéz":   minSpeed = 4; break;
            default:        minSpeed = 1; break;
        }

        int speed = minSpeed + random.nextInt(3);
        if (!directionRight) speed *= -1;

        int startX = directionRight ? -tileSize * 2 : screenWidth;
        BufferedImage tramImg = images.get(8);

        gameObjects.add(new Tram(startX, y, tileSize , tileSize, speed, tramImg));
    }

    private void createSafeLane(int y) {
        // Feltételezzük, hogy a 10-es kép a járda/fű
        // Ellenőrizd: ha nincs 10 képed, dobj ide 8-ast!
        BufferedImage safeImg = images.get(12);

        roads.add(new Road(safeImg, 0, y));
        roads.add(new Road(safeImg, 8 * tileSize, y));
    }



    // ---------------------------------------------------------

    public synchronized List<GameObject> getGameObjects() { return new ArrayList<>(gameObjects); }
    public Player getPlayer() { return player; }
    public synchronized List<Road> getRoads() { return new ArrayList<>(roads); }
    public int getScore() { return score; }

    public void checkScrollCondition() {
        if (player.getY() < screenHeight / 4 && !jump && !scrollDown) {
            scrollDown = true;
        }
    }

    public synchronized void performScrollStep() {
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

    // Törlés, ha kiment a képernyőről (memória védelem)
    public synchronized void deleteIfOutOfScreen() {
        // Töröljük azokat az objektumokat, amik már nagyon lent vannak (pl. képernyő alatt 200px)
        gameObjects.removeIf(go -> go.getY() > screenHeight + tileSize );
        roads.removeIf(r -> r.getY() > screenHeight + tileSize);
    }

    // --- CIKLIKUS MOZGATÁS (FONTOS!) ---
    // Hogy a kocsik ne tűnjenek el örökre, ha kimennek oldalra, vissza kell rakni őket a túloldalra.
    private void wrapAroundObjects() {
        for (GameObject go : gameObjects) {
            // Ha kiment jobb oldalt -> jöjjön vissza bal oldalt
            if (go.getSpeed() > 0 && go.getX() > screenWidth) {
                go.setX(-go.getWidth());
            }
            // Ha kiment bal oldalt -> jöjjön vissza jobb oldalt
            else if (go.getSpeed()< 0 && go.getX() + go.getWidth() < 0) {
                go.setX(screenWidth);
            }
        }
    }

    public synchronized boolean updatePositionsAndCheckCollision() {
        boolean collision = false;

        // Ellenőrizzük, hogy a kocsik körbejárjanak-e
        wrapAroundObjects();

        for (GameObject go : gameObjects) {
            if (player.hasCollided(go)) collision = true;
            // A kocsik vízszintes mozgatása
            go.move();
        }
        return collision;
    }

    public void stopScroll() {
        scrollDown = false;
        player.setSpeedY(0);

        // Scroll után takarítás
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

    public synchronized void moveWorldStep() {
        for (GameObject go : gameObjects) {
            go.cameraMove(1);
        }
        for(Road road : roads) {
            road.moveDown(1);
        }
        player.cameraMove();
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
        // Ez a metódus most a legfelső (top) objektumot kellene keresse,
        // hiszen felfelé építkezünk ("Lowest" Y koordináta a képernyőn fent kisebb).
        // A te eredeti kódodban ez kicsit zavaros volt, ezért javítjuk:
        // A legkisebb Y koordinátájú utat keressük meg.

        int minY = screenHeight;
        for (Road r : roads) {
            if (r.getY() < minY) {
                minY = r.getY();
            }
        }
        // Ha nincs út, akkor a képernyő teteje felett kezdünk
        if (roads.isEmpty()) return -tileSize;

        return minY;
    }

    // --- GENERÁLÁS Scroll és Idő alapján ---

    public synchronized void addIfGlobal() {
        if(globalOffsetY == 0) {
            // Megkeressük a legfelső út Y koordinátáját, és eggyel fölé rakjuk az újat
            int nextY = GetLowestObjectY() - tileSize;
            generateRandomLane(nextY);
        }
    }

    public synchronized void addIfScroll(int scrollcounter) {
        if(scrollcounter == 0) {
            // Scroll közben is kell generálni, ha szükséges
            int nextY = GetLowestObjectY() - tileSize;
            // Csak akkor generálunk, ha tényleg "lecsúszott" a világ teteje
            if (nextY > -tileSize * 2) {
                generateRandomLane(nextY );
            }
        }
    }
}