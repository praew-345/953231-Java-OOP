
public class StringManipulator {

    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1 == s3: " + (s1 == s3));
        System.out.println("s1.equals(s3): " + s1.equals(s3));

        StringBuilder sb = new StringBuilder("programming");
        String result1 = sb.insert(0, "fun").toString();
        System.out.println("Result: " + result1);

        String result2 = sb.append(" is great").toString();
        System.out.println("Result: " + result2);

        String result3 = sb.delete(0, 3).toString();
        System.out.println("Result: " + result3);
    }
}
