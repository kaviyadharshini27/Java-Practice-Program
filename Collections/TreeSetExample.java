import java.util.*;

public class TreeSetExample {

    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(40, 10, 30, 20));
        System.out.println(set);
        System.out.println("First: " + set.first() + ", Last: " + set.last());
    }
}
