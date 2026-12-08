public class ArithmeticExceptionExample {

    public static void main(String[] args) {
        try {
            int result = 50 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
