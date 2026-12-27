
public class WrapperDemo {

    public static void main(String[] args) {
        System.out.println("Maximum value of Integer: " + Integer.MAX_VALUE);
        System.out.println("Minimum value of Integer: " + Integer.MIN_VALUE);
        System.out.println();

        Integer intObj = Integer.valueOf("500");
        Double doubleObj = Double.valueOf("123.45");
        System.out.println("Integer object: " + intObj);
        System.out.println("Double object: " + doubleObj);

        int convertedInt = intObj.intValue();
        System.out.println("Converted int value: " + convertedInt);
        System.out.println();

        int parsedInt = Integer.parseInt("1999");
        System.out.println("Parsed int value: " + parsedInt);
    }
}
