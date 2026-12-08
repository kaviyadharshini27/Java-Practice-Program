import java.util.*;

public class RemoveDuplicateElements {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        Set<Integer> unique = new LinkedHashSet<>();
        for (int n : arr) {
            unique.add(n);
        }
        System.out.println("Without duplicates: " + unique);
    }
}
