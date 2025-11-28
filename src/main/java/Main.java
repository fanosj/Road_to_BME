import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1. Létrehozzuk a nézetet (méret még ismeretlen)
            GameView view = new GameView(null);

            // 2. Létrehozzuk az ablakot és beletesszük a nézetet (ablak még pici)
            GameWindow window = new GameWindow(view);

            // 3. Létrehozzuk a Controllert.
            // FONTOS: A konstruktorában a Controller beállítja a Modelt a View-nak,
            // és a View ekkor kiszámolja a saját preferált méretét (pl. 1600x1200).
            new GameController(view);

            // 4. MOST, hogy a View már tudja a méretét, "csomagoljuk" az ablakot.
            // Az ablak rákérdez a View méretére, és igazodik hozzá.
            window.pack();

            // 5. Középre igazítjuk a már helyes méretű ablakot.
            window.setLocationRelativeTo(null);

            // 6. Megjelenítjük.
            window.setVisible(true);

            // Fókusz kérése a billentyűzethez.
            view.requestFocusInWindow();
        });
    }
}