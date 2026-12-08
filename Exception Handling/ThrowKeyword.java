public class ThrowKeyword {

    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Not eligible to vote");
        }
        System.out.println("Eligible to vote");
    }

    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
