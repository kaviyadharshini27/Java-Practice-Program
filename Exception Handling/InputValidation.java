import java.util.*;

public class InputValidation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter your age (1 to 120): ");
            if (!sc.hasNextLine()) {
                return;
            }
            try {
                int age = Integer.parseInt(sc.nextLine().trim());
                if (age < 1 || age > 120) {
                    throw new IllegalArgumentException("Age out of range");
                }
                System.out.println("Valid age: " + age);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
