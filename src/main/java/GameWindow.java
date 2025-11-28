import javax.swing.*;

// Ez az osztály felel a játék ablakáért (a keretért).
public class GameWindow extends JFrame {

    public GameWindow(GameView view) {
        // Ablak beállításai
        this.setTitle("Road to BME - Pro MVC Version");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // Hozzáadjuk a játék "vásznát" (a GameView JPanelt) az ablakhoz
        this.add(view);

        // Az ablak méretét a benne lévő tartalomhoz (GameView preferált méretéhez) igazítjuk
        //this.pack();

        // Középre igazítás (csak a pack() után működik jól)
        //this.setLocationRelativeTo(null);

        // Megjegyzés: a setVisible(true)-t nem itt hívjuk, hanem a Main-ben,
        // amikor már minden készen áll.
    }
}