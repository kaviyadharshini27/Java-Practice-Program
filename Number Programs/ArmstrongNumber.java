import java.util.*;

public class ArmstrongNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int n = sc.nextInt();
        int digits = String.valueOf(n).length();
        long sum = 0;
        for (int t = n; t > 0; t /= 10) {
            sum += (long) Math.pow(t % 10, digits);
        }
        System.out.println(sum == n ? "Armstrong number" : "Not an Armstrong number");
    }
}
