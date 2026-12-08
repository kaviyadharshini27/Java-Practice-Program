import java.util.*;

public class ProductOfDigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long product = 1;
        for (int t = n; t != 0; t /= 10) {
            product *= Math.abs(t % 10);
        }
        System.out.println("Product of digits: " + (n == 0 ? 0 : product));
    }
}
