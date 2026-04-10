import javax.swing.*;
import java.awt.*;

public class EcoEditorWindow extends JFrame {

    private final PixelMatrixDisplay display;

    public EcoEditorWindow(PixelMatrixDisplay display) {
        this.display = display;

        setTitle("Growth Editor");
        setSize(300, 400);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Plant", createPlantPanel());
        tabs.add("Forest", createForestPanel());
        tabs.add("Fire", createFirePanel());

        add(tabs, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createPlantPanel() {
        JTextField plantBase;
        JTextField waterBoost;
        JTextField plantBoost;
        JTextField forestBoost;



        JPanel p = new JPanel(new GridLayout(0, 2));

        var r = display.ecoRules.plant;

        plantBase = new JTextField(String.valueOf(r.baseGrowth));
        waterBoost = new JTextField(String.valueOf(r.waterBoost));
        plantBoost = new JTextField(String.valueOf(r.plantBoost));
        forestBoost= new JTextField(String.valueOf(r.forestBoost));


        p.add(new JLabel("Base Growth")); p.add(plantBase);
        p.add(new JLabel("Water Boost")); p.add(waterBoost);
        p.add(new JLabel("Plant Boost")); p.add(plantBoost);
        p.add(new JLabel("Forest Boost")); p.add(forestBoost);

        JButton apply = new JButton("Apply");
        apply.addActionListener(e -> {
            r.baseGrowth = parse(plantBase);
            r.waterBoost = parse(waterBoost);
            r.plantBoost = parse(plantBoost);
            r.forestBoost = parse(forestBoost);
;
        });

        p.add(apply);

        return p;
    }

    private JPanel createForestPanel() {
        JTextField forestBase;
        JTextField plantBoost;
        JTextField forestBoost;
        JTextField waterBoost;


        JPanel p = new JPanel(new GridLayout(0, 2));

        var r = display.ecoRules.forest;

        forestBase = new JTextField(String.valueOf(r.baseGrowth));
        plantBoost = new JTextField(String.valueOf(r.plantBoost));
        forestBoost = new JTextField(String.valueOf(r.forestBoost));
        waterBoost = new JTextField(String.valueOf(r.waterBoost));

        p.add(new JLabel("Base Growth")); p.add(forestBase);
        p.add(new JLabel("Plant Boost")); p.add(plantBoost);
        p.add(new JLabel("Forest Boost")); p.add(forestBoost);
        p.add(new JLabel("Water Boost")); p.add(waterBoost);

        JButton apply = new JButton("Apply");
        apply.addActionListener(e -> {
            r.baseGrowth = parse(forestBase);
            r.plantBoost = parse(plantBoost);
            r.forestBoost = parse(forestBoost);
            r.waterBoost = parse(waterBoost);
        });

        p.add(apply);

        return p;
    }

    private JPanel createFirePanel() {
        JTextField ignition;
        JTextField fireBoost;
        JTextField maxAge;

        JPanel p = new JPanel(new GridLayout(0, 2));

        var r = display.ecoRules.fire;

        ignition = new JTextField(String.valueOf(r.ignitionChance));
        fireBoost = new JTextField(String.valueOf(r.fireBoost));
        maxAge = new JTextField(String.valueOf(r.MaxAge));

        p.add(new JLabel("Ignition Chance")); p.add(ignition);
        p.add(new JLabel("Fire Boost")); p.add(fireBoost);
        p.add(new JLabel("Max Age")); p.add(maxAge);

        JButton apply = new JButton("Apply");
        apply.addActionListener(e -> {
            r.ignitionChance = parse(ignition);
            r.fireBoost = parse(fireBoost);
            r.MaxAge = (int) parse(maxAge);
        });

        p.add(apply);

        return p;
    }

    private double parse(JTextField f) {
        try {
            return Double.parseDouble(f.getText());
        } catch (Exception e) {
            return 0;
        }
    }
}
