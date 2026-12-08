import java.util.*;

public class SumOfDigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int t = n; t != 0; t /= 10) {
            sum += Math.abs(t % 10);
        }
        System.out.println("Sum of digits: " + sum);
    }
}
