public class MinMaxUsingSearch {

    public static void main(String[] args) {
        int[] arr = {34, 7, 89, 2, 56};
        int min = arr[0], max = arr[0];
        for (int n : arr) {
            min = Math.min(min, n);
            max = Math.max(max, n);
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }
}
