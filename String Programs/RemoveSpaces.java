import java.util.*;

public class RemoveSpaces {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Result: " + s.replaceAll("\\s", ""));
    }
}
