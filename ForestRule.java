import java.util.Random;

class ForestRule implements Rule {

    private final Random rand = new Random();

    @Override
    public PixelMatrixDisplay.Pixel apply(
            int x, int y,
            PixelMatrixDisplay.Pixel[][] grid,
            GlobalParameters params) {

        PixelMatrixDisplay.Pixel current = grid[y][x];

        // nur PLANT kann zu FOREST werden
        if (current.type != PixelMatrixDisplay.PixelType.PLANT) {
            return current;
        }

        //get parameteres form ecoRules class
        EcoRules.ForestRules r = params.display.ecoRules.forest;

        int plantNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.PLANT);
        int forestNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FOREST);
        int waterNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.WATER);

        double chance = r.baseGrowth;

        chance += plantNeighbors * r.plantBoost;
        chance += forestNeighbors * r.forestBoost;
        chance += waterNeighbors * r.waterBoost;

        if (rand.nextDouble() < chance) {
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FOREST);
        }

        return current;
    }
}