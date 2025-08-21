
package ajustesgrafico;

import java.awt.Color;

public class Rectangulo {
    private final int width;
    private final int height;
    private final Color color;

    public Rectangulo(int width, int height, Color color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Color getColor() {
        return color;
    }
}
