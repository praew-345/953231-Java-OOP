
import java.util.Random;

public class Lab4_Math {

    public static void main(String[] args) {
        double a = 3.0;
        double b = 4.0;
        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("The hypotenuse is: " + c);

        Random rand = new Random(20);

        System.out.print("Random sequence (Seed 20): ");
        for (int i = 0; i < 5; i++) {
            int randomNum = rand.nextInt(100);
            System.out.print(randomNum + " ");
        }
        System.out.println();

        int diceRoll = rand.nextInt(6) + 1;
        System.out.println("Dice roll (1-6): " + diceRoll);

    }
}
