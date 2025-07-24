import java.util.Random;

class FireRule implements Rule {
    Random rand = new Random();

    @Override
    public PixelMatrixDisplay.Pixel apply(int x, int y, PixelMatrixDisplay.Pixel[][] grid, GlobalParameters params) {
        PixelMatrixDisplay.Pixel current = grid[y][x];

        if (current.type == PixelMatrixDisplay.PixelType.FIRE) {
            current.age++;
            if (current.age > 5) {
                return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.DIRT);
            }
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FIRE, current.age);
        }

        if (current.type == PixelMatrixDisplay.PixelType.FOREST) {
            int fireNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FIRE);
            double chance = 0.000005 + fireNeighbors * 0.05;
            chance *= (1.0 + params.temperature);

            if (rand.nextDouble() < chance) {
                return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FIRE);
            }
        }

        return new PixelMatrixDisplay.Pixel(current.type, current.age + 1);
    }
}
