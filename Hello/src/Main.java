import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] original = {4, 3, 6, 2};
        System.out.println("Original array: " + Arrays.toString(original));

        // Selection Sort
        int[] num = original.clone();
        selectionSort(num);
        System.out.println("After Selection Sort: " + Arrays.toString(num));

        // Quick Sort
        int[] num2 = original.clone();
        quickSort(num2, 0, num2.length - 1);
        System.out.println("After Quick Sort: " + Arrays.toString(num2));

        // Bubble Sort
        int[] num3 = original.clone();
        bubbleSort(num3);
        System.out.println("After Bubble Sort: " + Arrays.toString(num3));
    }

    private static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Swap pivot
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}