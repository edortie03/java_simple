public class SearchIndex {
    public static void main(String[] args) {
        // Define a list of numbers
        int[] list = {8, 5, 3, 7, 5, 2};  // You can change these numbers

        // Number to search for
        int target = 5;

        // Call the search method
        int index = search(list, target);

        // Display the result
        if (index != -1) {
            System.out.println("Number found at index: " + index);
        } else {
            System.out.println("Number not found.");
        }
    }

    // Simple method to find the first index of a number
    public static int search(int[] list, int number) {
        for (int i = 0; i < list.length; i++) {
            if (list[i] == number) {
                return i;
            }
        }
        return -1;
    }
}
