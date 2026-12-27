
public class TestAggregation {

    public static void main(String[] args) {
        Address home = new Address("123 Main St", "Chiang Mai", "50000");
        Student student = new Student("692115032", "Pitchayatida Pianchana", home);
        System.out.println(student.getStudentInfo());
    }
}
