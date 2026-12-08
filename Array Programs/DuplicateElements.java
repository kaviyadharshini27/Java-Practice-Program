import java.util.*;

public class DuplicateElements {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 2};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int n : arr) {
            if (!seen.add(n)) {
                duplicates.add(n);
            }
        }
        System.out.println("Duplicates: " + duplicates);
    }
}
