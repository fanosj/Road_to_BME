public class GameLoop implements Runnable {

    private GameModel model;
    private GameView view;
    private boolean isRunning = true;

    // A számlálók az időzítés részei, ezért itt a helyük
    private int counter = 0;
    private int jumpCounter = 0;
    private int scrollCounter = 0;

    public GameLoop(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }

    public void stop() {
        isRunning = false;
    }

    @Override
    public void run() {
        while (isRunning) {
            counter++;

            // 1. Logika (Model frissítése az idő függvényében)

            // Pálya görgetés kezdésének ellenőrzése
            model.checkScrollCondition();

            // Görgetés folyamata
            if (model.scrollDown) {
                model.performScrollStep();
                scrollCounter++;
                if (scrollCounter >= 5) {
                    model.stopScroll();
                    scrollCounter = 0;
                }
            }

            // Ugrás folyamata
            if (model.jump) {
                if (jumpCounter < 5) {
                    model.performJumpStep();
                    jumpCounter++;
                } else {
                    model.stopJump();
                    jumpCounter = 0;
                }
            }

            // Világ lassú mozgása (minden 10. tickben)
            if(counter >= 10){
                model.moveWorldStep();
                counter = 0;
            }

            // Ütközés és autók mozgatása
            boolean collision = model.updatePositionsAndCheckCollision();

            // 2. Megjelenítés
            view.repaint();

            if(collision) {
                System.out.println("Game Over!");
                stop();
            }

            try {
                Thread.sleep(16); // kb. 60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
