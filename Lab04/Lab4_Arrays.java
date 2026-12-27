
import java.util.Arrays;
import java.util.Scanner;

public class Lab4_Arrays {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Value " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        Arrays.sort(numbers);

        System.out.print("Sort Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Enter a number to serch for: ");
        int target = input.nextInt();

        int index = Arrays.binarySearch(numbers, target);

        if (index >= 0) {
            System.out.println("Found " + target + " at sorted index: " + index);
        } else {
            System.out.println(target + " was not found in the array.");
        }

        input.close();
    }
}
