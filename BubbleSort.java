/**
 * Bubble Sort
 * Time: O(n²) | Space: O(1)
 * Repeatedly swaps adjacent elements if they're in the wrong order.
 */
public class BubbleSort {

    public static int[] bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no swaps happened, array is already sorted
            if (!swapped) break;
        }

        return arr;
    }

    // Helper to print arrays
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        printArray(bubbleSort(new int[]{64, 34, 25, 12, 22, 11, 90})); // [11, 12, 22, 25, 34, 64, 90]
        printArray(bubbleSort(new int[]{5, 1, 4, 2, 8}));               // [1, 2, 4, 5, 8]
        printArray(bubbleSort(new int[]{1}));                            // [1]
    }
}
