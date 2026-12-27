public class Car {
    // Attribute
    private String color;
    private int speed;
    private int mileage;

    // Constructor
    public Car (String col) {
        color = col;
        speed = 0;
        mileage = 0;
    }

    // Get Method
    public String getColor() {
        return this.color;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getMileage() {
        return this.mileage;
    }

    // Set Method
    public void setSpeed(int spd) {
        this.speed = spd;
    }

    public void setMileage(int ml) {
        this.mileage = ml;
    }

    // Display Method
    // public void displayCar() {
    //     System.out.println("Color: " + this.color);
    //     System.out.println("Speed: " + this.speed);
    //     System.out.println("Mileage: " + this.mileage);
    // }

}