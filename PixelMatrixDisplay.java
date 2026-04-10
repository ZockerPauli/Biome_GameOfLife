import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class PixelMatrixDisplay extends JPanel {

    public static final int WIDTH = 730;
    public static final int HEIGHT = 500;
    public final EcoRules ecoRules = new EcoRules();

    enum PixelType {
        EMPTY, FIRE, WATER, PLANT, DIRT, FOREST
    }

    public static class Pixel {
        public PixelType type;
        public int age;

        public Pixel(PixelType type) {
            this.type = type;
            this.age = 0;
        }

        public Pixel(PixelType type, int age) {
            this.type = type;
            this.age = age;
        }
    }

    public Pixel[][] grid = new Pixel[HEIGHT][WIDTH];
    public PixelType currentType = PixelType.FIRE;
    public int brushSize = 1;

    private final GlobalParameters globalParams = new GlobalParameters();

    private final PlantRule plantRule = new PlantRule();
    private final ForestRule forestRule = new ForestRule();
    private final FireRule fireRule = new FireRule();

    private JButton pauseBtn;
    private boolean running = false;
    private Timer timer;

    public PixelMatrixDisplay() {


        globalParams.display = this;

        // Init grid
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                grid[y][x] = new Pixel(PixelType.DIRT);
            }
        }




        // Mouse input
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { paintCell(e); }
            @Override public void mouseDragged(MouseEvent e) { paintCell(e); }

            private void paintCell(MouseEvent e) {
                int cellSize = Math.min(getWidth() / WIDTH, getHeight() / HEIGHT);
                int cx = e.getX() / cellSize;
                int cy = e.getY() / cellSize;

                int radius = brushSize / 2;

                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dx = -radius; dx <= radius; dx++) {
                        int x = cx + dx;
                        int y = cy + dy;
                        if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                            grid[y][x] = new Pixel(currentType);
                        }
                    }
                }
                repaint();
            }
        };
        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);

        // Timer for simulation update
        timer = new Timer(10, e ->{
            updateSimulation();
        });

    }

    private void toggleSimulation(){
        if(running){
            timer.stop();
            running=false;
            pauseBtn.setText("Start");
        }
        else{
            timer.start();
            running=true;
            pauseBtn.setText("Pause");
        }

    }

    private void updateSimulation() {

        Pixel[][] newGrid = new Pixel[HEIGHT][WIDTH];

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {

                Pixel current = grid[y][x];

                Pixel result = current;

                Pixel plantResult = plantRule.apply(x, y, grid, globalParams);
                Pixel forestResult = forestRule.apply(x, y, grid, globalParams);
                Pixel fireResult = fireRule.apply(x, y, grid, globalParams);

                // simple priority system (important!)
                if (fireResult.type != current.type) {
                    result = fireResult;
                } else if (forestResult.type != current.type) {
                    result = forestResult;
                } else if (plantResult.type != current.type) {
                    result = plantResult;
                }

                newGrid[y][x] = result;
            }
        }

        grid = newGrid;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int CELL_SIZE = Math.min(getWidth() / WIDTH, getHeight() / HEIGHT);

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                g.setColor(getColor(grid[y][x].type));
                g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                g.setColor(new Color(180, 180, 180));
                //g.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    public Color getColor(PixelType type) {
        return switch (type) {
            case EMPTY -> new Color(220, 220, 220);
            case FIRE -> new Color(255, 100, 100);
            case WATER -> new Color(100, 170, 255);
            case PLANT -> new Color(120, 200, 120);
            case DIRT -> new Color(140, 100, 80);
            case FOREST -> new Color(90, 150, 90);
        };
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pixel Matrix Simulation");
        PixelMatrixDisplay panel = new PixelMatrixDisplay();

        new IntroWindow(panel);

        // TOOLPANEL with modern styling
        JPanel toolPanel = new JPanel();
        toolPanel.setLayout(new BoxLayout(toolPanel, BoxLayout.Y_AXIS));
        toolPanel.setBackground(new Color(190, 190, 190));
        toolPanel.setPreferredSize(new Dimension(200, 600));

        JLabel label = new JLabel("Elemente:");
        styleLabel(label);
        toolPanel.add(label);


        JButton editorBtn  = createStyledButton("Growth Parameters", new Color(180, 180, 250));
        editorBtn.addActionListener(e ->new EcoEditorWindow(panel));
        toolPanel.add(Box.createVerticalStrut(10));
        toolPanel.add(editorBtn );

        panel.pauseBtn = createStyledButton("Start", new Color(180, 180, 250));
        panel.pauseBtn.addActionListener(e -> panel.toggleSimulation());
        toolPanel.add(Box.createVerticalStrut(10));
        toolPanel.add(panel.pauseBtn);

        for (PixelType type : PixelType.values()) {
            if (type == PixelType.EMPTY) continue;
            JButton btn = createStyledButton(type.name(), panel.getColor(type));
            btn.addActionListener(e -> panel.currentType = type);
            toolPanel.add(Box.createVerticalStrut(6));
            toolPanel.add(btn);
        }

        toolPanel.add(Box.createVerticalStrut(12));

        JLabel brushLabel = new JLabel("Pinselgröße:");
        styleLabel(brushLabel);
        toolPanel.add(brushLabel);

        JSlider brushSizeSlider = new JSlider(JSlider.HORIZONTAL, 1, 10, 1);
        brushSizeSlider.setMajorTickSpacing(1);
        brushSizeSlider.setPaintTicks(true);
        brushSizeSlider.setPaintLabels(true);
        brushSizeSlider.setSnapToTicks(true);
        brushSizeSlider.setBackground(new Color(190, 190, 190));
        brushSizeSlider.setAlignmentX(Component.CENTER_ALIGNMENT);
        brushSizeSlider.addChangeListener(e -> panel.brushSize = brushSizeSlider.getValue());
        toolPanel.add(brushSizeSlider);

        toolPanel.add(Box.createVerticalStrut(20));

        JButton clearBtn = createStyledButton("Zurücksetzen", new Color(150, 150, 150));
        clearBtn.addActionListener(e -> {
            for (int y = 0; y < HEIGHT; y++)
                for (int x = 0; x < WIDTH; x++)
                    panel.grid[y][x] = new Pixel(PixelType.DIRT);
            panel.repaint();
        });
        toolPanel.add(clearBtn);

        frame.setLayout(new BorderLayout());
        frame.add(toolPanel, BorderLayout.EAST);
        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        new IntroWindow(panel);
    }

    private static JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(160, 30));
        btn.setMaximumSize(new Dimension(160, 30));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private static void styleLabel(JLabel label) {
        label.setForeground(Color.DARK_GRAY);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }
}
