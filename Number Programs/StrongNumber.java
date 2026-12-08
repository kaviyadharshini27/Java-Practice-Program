import java.util.*;

public class StrongNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int t = n; t > 0; t /= 10) {
            int fact = 1;
            for (int i = 2; i <= t % 10; i++) {
                fact *= i;
            }
            sum += fact;
        }
        System.out.println(n > 0 && sum == n ? "Strong number" : "Not a strong number");
    }
}
