public class MyRectangle {
    
    public static void main(String[] args) {
        // Create Object
        Rectangle square = new Rectangle(5.0f, 5.0f);
        Rectangle non_square = new Rectangle(8.0f, 5.0f);

        System.out.println("Sqare 5 * 5");
        System.out.println("Area: " + square.getArea());
        System.out.println("Perimeter: " + square.getPerimeter());
        
        System.out.println();

        System.out.println("Non-square 8 * 5");
        System.out.println("Area: " + non_square.getArea());
        System.out.println("Perimeter: " + non_square.getPerimeter());
    }
}
