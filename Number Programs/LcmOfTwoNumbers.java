import java.util.*;

public class LcmOfTwoNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two positive numbers: ");
        int x = sc.nextInt(), y = sc.nextInt();
        int a = x, b = y;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        System.out.println("LCM: " + (long) x / a * y);
    }
}
