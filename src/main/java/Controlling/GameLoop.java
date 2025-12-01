package Controlling;
import GameSystem.*;

public class GameLoop implements Runnable {

    private GameController controller;
    private GameModel model;
    private GameView view;
    private boolean isRunning = true;

    // A számlálók az időzítés részei, ezért itt a helyük
    private int counter = 0;
    private int jumpCounter = 0;
    private int scrollCounter = 0;
    private boolean isPaused = false;

    public GameLoop(GameModel model, GameView view,GameController controller) {
        this.controller = controller;
        this.model = model;
        this.view = view;
    }
    public void togglePause() {
        isPaused = !isPaused;
    }
    public boolean isPaused() {
        return  isPaused;
    }

    public void stop() {
        isRunning = false;
    }

    @Override
    public void run() {
        while (isRunning) {
            if(!isPaused) {
                model.checkScrollCondition();
                if (model.scrollDown) {
                    model.addIfScroll(scrollCounter);
                    model.performScrollStep();
                    scrollCounter++;
                    if (scrollCounter >= 5) {
                        model.stopScroll();
                        scrollCounter = 0;
                    }
                }

                if(counter >= 10){
                    model.addIfGlobal();
                    model.moveWorldStep();
                    counter = 0;
                    model.UpdateGlobalOffsetY();
                }
                counter++;

                if (model.jump) {
                    if (jumpCounter < 5) {
                        model.updatePlayerImgIndex();
                        model.performJumpStep();
                        jumpCounter++;
                    } else {
                        model.stopJump();
                        jumpCounter = 0;
                    }
                }


                boolean collision = model.updatePositionsAndCheckCollision();


                if(collision) {
                    if(collision) {
                        System.out.println("Game Over!");
                        stop(); // Loop leállítása

                        // ÚJ: Szólunk a Controllernek, hogy vége
                        controller.handleGameOver();
                    }
                }
            }

            view.repaint();

            try {
                Thread.sleep(16); // kb. 60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
