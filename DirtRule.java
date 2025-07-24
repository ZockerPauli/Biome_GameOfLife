import java.util.Random;

class DirtRule implements Rule {
    Random rand = new Random();

    @Override
    public PixelMatrixDisplay.Pixel apply(int x, int y, PixelMatrixDisplay.Pixel[][] grid, GlobalParameters params) {
        int grass = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.PLANT);
        int water = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.WATER);
        int forest = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FOREST);

        double chance = 0.00001 + grass * 0.01 + water * 0.03 + forest * 0.005;
        chance *= (1.0 + params.humidity);

        if (rand.nextDouble() < chance) {
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.PLANT, 0);
        }

        if (rand.nextDouble() < forest * 0.001) {
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FOREST, 0);
        }

        return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.DIRT, 0);
    }
}
