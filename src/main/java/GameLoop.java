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
            model.checkScrollCondition();

            if (model.scrollDown) {
                model.performScrollStep();
                scrollCounter++;
                if (scrollCounter >= 5) {
                    model.stopScroll();
                    scrollCounter = 0;
                }
            }

            if (model.jump) {
                if (jumpCounter < 5) {
                    model.performJumpStep();
                    jumpCounter++;
                } else {
                    model.stopJump();
                    jumpCounter = 0;
                }
            }

            if(counter >= 10){
                model.moveWorldStep();
                counter = 0;
            }

            boolean collision = model.updatePositionsAndCheckCollision();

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
