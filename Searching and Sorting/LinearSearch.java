public class LinearSearch {

    public static void main(String[] args) {
        int[] arr = {10, 25, 30, 45};
        int key = 30;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                index = i;
                break;
            }
        }
        System.out.println(index >= 0 ? "Found at index " + index : "Not found");
    }
}
