public class SecondSmallestElement {

    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 7, 89, 23};
        Integer first = null, second = null;
        for (int n : arr) {
            if (first == null || n < first) {
                second = first;
                first = n;
            } else if (n > first && (second == null || n < second)) {
                second = n;
            }
        }
        System.out.println(second == null ? "No second smallest" : "Second smallest: " + second);
    }
}
