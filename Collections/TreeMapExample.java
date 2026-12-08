import java.util.*;

public class TreeMapExample {

    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Ravi", 80);
        map.put("Anu", 90);
        map.put("Meena", 85);
        System.out.println(map); // sorted by key
    }
}
