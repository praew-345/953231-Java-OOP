public class MyCar {
    
    public static void main(String[] args) {
        // Create Object
        Car Toyota = new Car("red");
        Toyota.setSpeed(200);
        Toyota.setMileage(1345);
        System.out.print("Toyota Color: " + Toyota.getColor());
        System.out.print(" Speed: " + Toyota.getSpeed());
        System.out.println(" Mileage: " + Toyota.getMileage());
        // Toyota.displayCar();

        Car Honda = new Car("blue");
        Honda.setSpeed(300);
        Honda.setMileage(8987);
        System.out.print("Honda Color: " + Honda.getColor());
        System.out.print(" Speed: " + Honda.getSpeed());
        System.out.println(" Mileage: " + Honda.getMileage());
        // Honda.displayCar();

        
    }
}
