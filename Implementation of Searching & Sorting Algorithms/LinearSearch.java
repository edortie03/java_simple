public class LinearSearch {

    // Method to perform linear search
    public static int linearSearch(int[] arr, int target) {
        // Iterate over each element in the array
        for (int i = 0; i < arr.length; i++) {
            // If the target is found, return the index
            if (arr[i] == target) {
                return i; // Return the index where the target is found
            }
        }
        // If target is not found, return -1
        return -1;
    }

    public static void main(String[] args) {
        // Example array
        int[] arr = {5, 2, 9, 1, 5, 6};
        
        // Example target value
        int target = 9;

        // Perform linear search
        int result = linearSearch(arr, target);
        
        // Output result
        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
