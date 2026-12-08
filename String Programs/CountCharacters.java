import java.util.*;

public class CountCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Characters with spaces: " + s.length());
        System.out.println("Characters without spaces: " + s.replaceAll("\\s", "").length());
    }
}
