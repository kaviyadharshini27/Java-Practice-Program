import java.util.*;

public class PrimeNumbersInRange {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start and end: ");
        int start = sc.nextInt(), end = sc.nextInt();
        for (int n = Math.max(start, 2); n <= end; n++) {
            boolean prime = true;
            for (int i = 2; i <= n / i; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }
}
