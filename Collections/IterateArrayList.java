import java.util.*;

public class IterateArrayList {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
        for (int n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        list.forEach(n -> System.out.print(n + " "));
        System.out.println();
    }
}
