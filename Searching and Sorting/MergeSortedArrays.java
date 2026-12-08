import java.util.*;

public class MergeSortedArrays {

    public static void main(String[] args) {
        int[] a = {1, 4, 7};
        int[] b = {2, 3, 8, 9};
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            result[k++] = a[i] <= b[j] ? a[i++] : b[j++];
        }
        while (i < a.length) {
            result[k++] = a[i++];
        }
        while (j < b.length) {
            result[k++] = b[j++];
        }
        System.out.println(Arrays.toString(result));
    }
}
