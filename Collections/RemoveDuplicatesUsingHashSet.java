import java.util.*;

public class RemoveDuplicatesUsingHashSet {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        // LinkedHashSet is a HashSet that keeps insertion order
        List<Integer> unique = new ArrayList<>(new LinkedHashSet<>(list));
        System.out.println(unique);
    }
}
