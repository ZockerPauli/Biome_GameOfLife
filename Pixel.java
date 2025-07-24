public class Pixel {
    public PixelMatrixDisplay.PixelType type;
    public int age;  // How long it's been in this state

    public Pixel(PixelMatrixDisplay.PixelType type) {
        this.type = type;
        this.age = 0;
    }
}
