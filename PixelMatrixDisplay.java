import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class PixelMatrixDisplay extends JPanel {

    public static final int WIDTH = 100;
    public static final int HEIGHT = 50;
    //public static final int CELL_SIZE = 10;

    enum PixelType {
        EMPTY, FIRE, WATER, PLANT, DIRT, FOREST
    }

    public PixelType[][] grid = new PixelType[HEIGHT][WIDTH];
    public PixelType currentType = PixelType.FIRE;
    public int brushSize = 1;

    private final GlobalParameters globalParams = new GlobalParameters();
    private final Map<PixelType, Rule> ruleMap = new HashMap<>();

    public PixelMatrixDisplay() {
        // Init grid
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                grid[y][x] = PixelType.DIRT;
            }
        }

        // Register rules
        ruleMap.put(PixelType.DIRT, new DirtRule());
        ruleMap.put(PixelType.PLANT, new ForestRule());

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
                            grid[y][x] = currentType;
                        }
                    }
                }
                repaint();
            }
        };
        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);

        // Timer for simulation update
        Timer timer = new Timer(200, e -> updateSimulation());
        timer.start();
    }

    private void updateSimulation() {
        PixelType[][] newGrid = new PixelType[HEIGHT][WIDTH];

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                PixelType current = grid[y][x];
                Rule rule = ruleMap.getOrDefault(current, (xx, yy, g, p) -> current);
                newGrid[y][x] = rule.apply(x, y, grid, globalParams);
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
                g.setColor(getColor(grid[y][x]));
                g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                g.setColor(Color.GRAY);
                g.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    public Color getColor(PixelType type) {
        return switch (type) {
            case EMPTY -> Color.WHITE;
            case FIRE -> Color.RED;
            case WATER -> new Color(173, 216, 230);
            case PLANT -> new Color(144, 238, 144);
            case DIRT -> new Color(139, 69, 19);
            case FOREST -> new Color(0, 100, 0);
        };
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pixel Matrix Simulation");
        PixelMatrixDisplay panel = new PixelMatrixDisplay();
        //panel.setPreferredSize(new Dimension(WIDTH * CELL_SIZE, HEIGHT * CELL_SIZE));

        JPanel toolPanel = new JPanel();
        toolPanel.setLayout(new BoxLayout(toolPanel, BoxLayout.Y_AXIS));

        for (PixelType type : PixelType.values()) {
            JButton btn = new JButton(type.name());
            btn.setBackground(panel.getColor(type));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.addActionListener(e -> panel.currentType = type);
            toolPanel.add(btn);
        }

        toolPanel.add(Box.createVerticalStrut(10));
        toolPanel.add(new JLabel("Brush Size:"));
        JComboBox<String> brushSelector = new JComboBox<>(new String[]{"1", "3", "5"});
        brushSelector.setSelectedIndex(0);
        brushSelector.addActionListener(e -> panel.brushSize = Integer.parseInt((String) brushSelector.getSelectedItem()));
        toolPanel.add(brushSelector);

        frame.setLayout(new BorderLayout());
        frame.add(toolPanel, BorderLayout.WEST);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
