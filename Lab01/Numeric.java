public class Numeric {

    public static void main(String[] args) {
        
        int day = 30;
        int total = 0;
        int deposit;

        for (int i = 1; i <= day; i++) {
            deposit = (int) Math.pow(2, i - 1);
            total += deposit;
            System.out.println("Day "+ i + " deposit " + deposit + " total is " + total);
            
        }


    }
}