import java.util.*;

public class PalindromeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long rev = 0;
        for (int t = n; t > 0; t /= 10) {
            rev = rev * 10 + t % 10;
        }
        System.out.println(n >= 0 && rev == n ? "Palindrome" : "Not a palindrome");
    }
}
