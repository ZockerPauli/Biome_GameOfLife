import java.util.Random;

class FireRule implements Rule {
    private final Random rand = new Random();

    @Override
    public PixelMatrixDisplay.Pixel apply(int x, int y, PixelMatrixDisplay.Pixel[][] grid, GlobalParameters params) {
        PixelMatrixDisplay.Pixel current = grid[y][x];
        EcoRules.FireRules r = params.display.ecoRules.fire;

        // fire ages, then dies into dirt
        if (current.type == PixelMatrixDisplay.PixelType.FIRE) {
            current.age++;
            if (current.age > r.MaxAge) {
                return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.DIRT);
            }
            return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FIRE, current.age);
        }

        // forest can ignite into fire
        if (current.type == PixelMatrixDisplay.PixelType.FOREST) {

            int fireNeighbors = countNeighbors(grid, x, y, PixelMatrixDisplay.PixelType.FIRE);

            double chance = r.ignitionChance;
            chance += fireNeighbors * r.fireBoost;
            chance *= (1.0 + params.temperature); // global effect

            if (rand.nextDouble() < chance) {
                return new PixelMatrixDisplay.Pixel(PixelMatrixDisplay.PixelType.FIRE);
            }
        }

        return current;
    }
}
