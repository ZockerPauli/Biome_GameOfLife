interface Rule {
    PixelMatrixDisplay.Pixel apply(int x, int y, PixelMatrixDisplay.Pixel[][] grid, GlobalParameters params);

    default int countNeighbors(PixelMatrixDisplay.Pixel[][] grid, int x, int y, PixelMatrixDisplay.PixelType target) {
        int count = 0;
        for (int dy = -2; dy <= 2; dy++) {
            for (int dx = -2; dx <= 2; dx++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx, ny = y + dy;
                if (nx >= 0 && nx < grid[0].length && ny >= 0 && ny < grid.length) {
                    if (grid[ny][nx].type == target) count++;
                }
            }
        }
        return count;
    }
}
