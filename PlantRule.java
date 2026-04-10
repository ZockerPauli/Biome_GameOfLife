import java.util.Random;

class PlantRule implements Rule {
    Random rand = new Random();

    @Override
    public PixelMatrixDisplay.Pixel apply(int x, int y, PixelMatrixDisplay.Pixel[][] grid, GlobalParameters params) {
        PixelMatrixDisplay.Pixel current = grid[y][x];

        //nur DIRT kann zu PLANt werden
        if(current.type != PixelMatrixDisplay.PixelType.DIRT){
            return current;
        }

        EcoRules.PlantRules r = params.display.ecoRules.plant;

        int grass = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.PLANT);
        int water = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.WATER);
        int forest = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FOREST);

        double chance = r.baseGrowth;
        chance += grass * r.plantBoost;
        chance += water * r.waterBoost;
        chance += forest * r.forestBoost;

        if (Math.random() < chance) {
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.PLANT);
        }

        return current;
    }

}
