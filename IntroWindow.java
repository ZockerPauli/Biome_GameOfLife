import javax.swing.*;
import java.awt.*;
import javax.swing.text.*;

public class IntroWindow extends JFrame {

    public IntroWindow(PixelMatrixDisplay sim) {

        setTitle("Simulation Info");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextPane textPane = new JTextPane();
        textPane.setEditable(false);



        StyledDocument doc = textPane.getStyledDocument();

        Style titleStyle = textPane.addStyle("title", null);
        StyleConstants.setBold(titleStyle, true);
        StyleConstants.setFontSize(titleStyle, 18);

        Style textStyle = textPane.addStyle("text", null);
        StyleConstants.setFontSize(textStyle, 14);

        try {
            doc.insertString(doc.getLength(), "Biome_GameOfLife\n\n", titleStyle);

            doc.insertString(doc.getLength(),
                    "• Die Welt ist standardmäßig mit DIRT gefüllt\n" +
                            "• DIRT kann zufällig zu PLANT werden\n" +
                            "• Diese Wahrscheinlichkeit wird durch die Nähe zu anderen Pflanzen erhöht\n" +
                            "• PLANT kann wiederrum zufällig zu FOREST werden\n" +
                            "• Auch der Wald wächst warscheinlicher neben anderen Wald-Pixeln\n" +
                            "• FOREST kann zufällig zu FIRE werden, das sich nach dem selbem System wie\n   PLANT und FOREST ausbreitet\n" +
                            "• Ein Feuer-Pixel hat eine Lebensdauer\n\n" +
                            "Alle diese Wachstumsparameter können in GrowthParameter verändert werden\n\n" +
                            "Drücke START um die Simulation zu beginnen (Fenster nicht schließen)",
                    textStyle
            );

        } catch (BadLocationException e) {
            e.printStackTrace();
        }

        add(textPane, BorderLayout.CENTER);

        setVisible(true);
    }
}