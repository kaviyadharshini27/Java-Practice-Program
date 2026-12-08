import java.util.*;

public class LinkedListExample {

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("B");
        list.addFirst("A");
        list.addLast("C");
        System.out.println(list);
        list.removeFirst();
        System.out.println(list);
    }
}
