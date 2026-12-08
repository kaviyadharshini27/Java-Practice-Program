import java.util.*;

public class CommonElements {

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {3, 4, 5, 6, 7};
        Set<Integer> first = new HashSet<>();
        for (int n : a) {
            first.add(n);
        }
        Set<Integer> common = new LinkedHashSet<>();
        for (int n : b) {
            if (first.contains(n)) {
                common.add(n);
            }
        }
        System.out.println("Common elements: " + common);
    }
}
