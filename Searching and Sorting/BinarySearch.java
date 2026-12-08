public class BinarySearch {

    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25, 30}; // must be sorted
        int key = 25;
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == key) {
                System.out.println("Found at index " + mid);
                return;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Not found");
    }
}
