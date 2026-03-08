/**
 * Quick Sort
 * Time: O(n log n) avg, O(n²) worst | Space: O(log n)
 * Picks a pivot, partitions the array around it, then recursively sorts each side.
 */
public class QuickSort {

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 7, 8, 9, 1, 5};
        quickSort(arr1, 0, arr1.length - 1);
        printArray(arr1); // [1, 5, 7, 8, 9, 10]

        int[] arr2 = {3, 3, 3};
        quickSort(arr2, 0, arr2.length - 1);
        printArray(arr2); // [3, 3, 3]

        int[] arr3 = {2, 1};
        quickSort(arr3, 0, arr3.length - 1);
        printArray(arr3); // [1, 2]
    }
}
