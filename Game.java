import javax.swing.*;

public class Game extends JFrame {
    JFrame frame = new JFrame("Biome_GameOfLife");

    public Game() {
        frame.setVisible(true);
        frame.setSize(100, 100);
    }

    public static void main(String[] args) {
        new Game();
    }

}
