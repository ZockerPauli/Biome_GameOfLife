import java.util.Random;

class ForestRule implements Rule {
    private final Random rand = new Random();

    @Override
    public PixelMatrixDisplay.PixelType apply(int x, int y, PixelMatrixDisplay.PixelType[][] grid, GlobalParameters params) {
        PixelMatrixDisplay.PixelType current = grid[y][x];

        if (current != PixelMatrixDisplay.PixelType.PLANT) {
            return current; // Only act on PLANT pixels
        }

        int plantNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.PLANT);
        int forestNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FOREST);

        //boolean conditionMet = plantNeighbors >= 7 || forestNeighbors >= 1;

        double chance = 0;

        if(plantNeighbors >= 7){
            chance = chance + 0.0001;
        }

        if(forestNeighbors >= 1){
            chance = chance + 0.01 * forestNeighbors;
        }

        if (rand.nextDouble() < chance) {
            return PixelMatrixDisplay.PixelType.FOREST;
        }

        return current;
    }
}
