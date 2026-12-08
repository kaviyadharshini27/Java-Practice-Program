import java.util.*;

public class SortStringsAlphabetically {

    public static void main(String[] args) {
        String[] names = {"Ravi", "anu", "Meena", "Kumar"};
        Arrays.sort(names, String.CASE_INSENSITIVE_ORDER);
        System.out.println(Arrays.toString(names));
    }
}
