public class BinarySearch {

    // Method to perform binary search on a sorted array
    public static int binarySearch(int[] arr, int target) {
        int low = 0;  // The starting index of the array
        int high = arr.length - 1;  // The last index of the array

        // Loop continues as long as low is less than or equal to high
        while (low <= high) {
            // Find the middle index of the current sub-array
            int mid = (low + high) / 2;

            // Check if the middle element is the target
            if (arr[mid] == target) {
                return mid; // Target found, return the index
            } 
            // If the target is greater than the middle element,
            // it must be in the right half of the array
            else if (arr[mid] < target) {
                low = mid + 1; // Move the low pointer to the right
            } 
            // If the target is less than the middle element,
            // it must be in the left half of the array
            else {
                high = mid - 1; // Move the high pointer to the left
            }
        }

        // If the loop exits without finding the target, return -1
        return -1; // Target not found in the array
    }

    public static void main(String[] args) {
        // Example of a sorted array
        int[] sortedArray = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        
        // The target value we are searching for
        int target = 11;

        // Call the binarySearch method and store the result
        int result = binarySearch(sortedArray, target);

        // Output the result based on whether the target was found
        if (result != -1) {
            System.out.println("Element " + target + " is found at index " + result + ".");
        } else {
            System.out.println("Element " + target + " is not in the list.");
        }
    }
}
