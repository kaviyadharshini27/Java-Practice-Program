import java.util.*;

public class HashSetExample {

    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("Java"); // duplicate is ignored
        System.out.println(set);
        System.out.println("Contains Java: " + set.contains("Java"));
    }
}
