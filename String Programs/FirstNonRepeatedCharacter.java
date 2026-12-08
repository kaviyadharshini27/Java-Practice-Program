import java.util.*;

public class FirstNonRepeatedCharacter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        for (char c : s.toCharArray()) {
            if (s.indexOf(c) == s.lastIndexOf(c)) {
                System.out.println("First non-repeated character: " + c);
                return;
            }
        }
        System.out.println("No non-repeated character");
    }
}
