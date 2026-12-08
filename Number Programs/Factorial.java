import java.util.*;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (0 to 20): ");
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Out of range");
            return;
        }
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        System.out.println("Factorial: " + fact);
    }
}
