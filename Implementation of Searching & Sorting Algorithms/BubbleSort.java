public class BubbleSort {
    public static void main(String[] args) {
        // Sample array to be sorted
        int[] arr = {5, 2, 9, 1, 5, 6};

        // Outer loop - number of passes
        for (int i = 0; i < arr.length - 1; i++) {
            // Inner loop - compare adjacent elements
            for (int j = 0; j < arr.length - 1 - i; j++) {
                // If the current element is greater than the next one, swap them
                if (arr[j] > arr[j + 1]) {
                    // Swapping values
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            // After each pass, the largest element moves to the end
        }

        // Print the sorted array
        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
