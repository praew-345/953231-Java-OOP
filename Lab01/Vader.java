public class Vader {

    public static void main(String[] args) {

        int day = 1;
        int total = 0;
        int deposit;

        while (total < 1000000) {
            deposit = (int) Math.pow(2, day - 1);
            total += deposit;
            System.out.println("Day "+ day + " Vader total saving " + total);
            day++;
        }
       
    }
}
