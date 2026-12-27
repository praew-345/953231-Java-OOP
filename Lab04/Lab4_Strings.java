
public class Lab4_Strings {

    public static void main(String[] args) {
        String data = "LogID: 582103 ";
        String trimmedData = data.trim();
        int colonIndex = trimmedData.indexOf(":");
        String idNumber = trimmedData.substring(colonIndex + 1).trim();

        System.out.println("After trim: " + idNumber);

        String upperData = trimmedData.toUpperCase();
        System.out.println("After convert: " + upperData);

        int length = trimmedData.length();
        System.out.println("Length of String: " + length);

        System.out.printf("| ID: %s | Length: %d |%n", upperData, length);

    }
}
