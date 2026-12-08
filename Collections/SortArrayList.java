import java.util.*;

public class SortArrayList {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(5, 2, 8, 1));
        Collections.sort(list);
        System.out.println("Ascending: " + list);
        list.sort(Collections.reverseOrder());
        System.out.println("Descending: " + list);
    }
}
