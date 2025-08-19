public class CustomArray {
    private int[] data;  // Array to store elements
    private int size;    // Tracks the number of elements in the array

    // Constructor to initialize the array with a specific capacity
    public CustomArray(int capacity) {
        data = new int[capacity]; // Initialize the array with given capacity
        size = 0; // Initially, the array is empty
    }

    // Adds a value to the array
    public void add(int value) {
        // If the array is full, resize it to double its capacity
        if (size == data.length) {
            resize();
        }
        data[size] = value; // Add the value at the current index (size)
        size++; // Increase the size after adding the value
    }

    // Resizes the array by doubling its capacity
    private void resize() {
        // Create a new array with double the capacity
        int[] newData = new int[data.length * 2];
        // Copy all elements from the old array to the new one
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        // Set the new array as the current data array
        data = newData;
    }

    // Returns the value at a given index
    public int get(int index) {
        // Check if the index is valid
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return data[index]; // Return the element at the index
    }

    // Prints all elements in the array
    public void print() {
        // Print each element in the array
        for (int i = 0; i < size; i++) {
            System.out.println(data[i]);
        }
    }

    // Returns the current number of elements in the array
    public int size() {
        return size;
    }

    public static void main(String[] args) {
        CustomArray customArray = new CustomArray(3); // Initialize with capacity 3

        customArray.add(10);
        customArray.add(20);
        customArray.add(30); // Will trigger resize because the array is full
        customArray.add(40);

        customArray.print(); // Print all elements in the array
    }
}
