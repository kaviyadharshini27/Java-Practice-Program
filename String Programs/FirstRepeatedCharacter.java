import java.util.*;

public class FirstRepeatedCharacter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        Set<Character> seen = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (!seen.add(c)) {
                System.out.println("First repeated character: " + c);
                return;
            }
        }
        System.out.println("No repeated character");
    }
}
