public class Rectangle {
    // Attribute
    private float cheight;
    private float cwidth;

    // Constructor
    public Rectangle(float height, float width) {
        this.cheight = height;
        this.cwidth = width;
    }

    // Method
    public float getArea() {
        return this.cheight * this.cwidth;
    }

    public float getPerimeter() {
        return 2 * (this.cheight + this.cwidth);
    }
}
