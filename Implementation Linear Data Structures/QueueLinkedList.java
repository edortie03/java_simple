// Node class represents a node in the linked list
class Node {
    int data;  // This holds the value of the node
    Node next; // This points to the next node in the linked list

    // Constructor to create a new node with the given data
    public Node(int data) {
        this.data = data;  // Set the node's data
        this.next = null;  // Initialize the next pointer to null (no next node initially)
    }
}

// Queue class implements the queue using a linked list
class Queue {
    private Node front, rear;  // Pointers to the front and rear of the queue
    private int size;          // Keeps track of the number of elements in the queue

    // Constructor to initialize an empty queue
    public Queue() {
        front = rear = null;  // Initially, both front and rear are null (empty queue)
        size = 0;             // The size of the queue is zero initially
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return front == null;  // If front is null, the queue is empty
    }

    // Method to add an element to the queue (enqueue operation)
    public void enqueue(int data) {
        // Create a new node with the given data
        Node newNode = new Node(data);

        // If the queue is empty, the new node becomes both the front and rear
        if (rear == null) {
            front = rear = newNode;  // Both front and rear point to the new node
        } else {
            // Otherwise, link the current rear node to the new node
            rear.next = newNode;
            rear = newNode;  // Update the rear to point to the new node
        }
        size++;  // Increment the size of the queue
    }

    // Method to remove and return the element from the front of the queue (dequeue operation)
    public int dequeue() {
        // If the queue is empty, we can't dequeue, return -1
        if (isEmpty()) {
            System.out.println("Queue is empty!");  // Print a message indicating the queue is empty
            return -1;  // Return -1 to indicate the operation couldn't be performed
        }

        // Get the data from the front node (this is the element to dequeue)
        int data = front.data;

        // Move the front pointer to the next node in the queue
        front = front.next;

        // If the front becomes null (i.e., the queue is empty), reset rear to null
        if (front == null) {
            rear = null;  // The queue is now empty, so rear should also be null
        }
        size--;  // Decrement the size of the queue
        return data;  // Return the dequeued element
    }

    // Method to peek at the front element without removing it
    public int peek() {
        // If the queue is empty, return -1
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return front.data;  // Return the data at the front of the queue
    }

    // Method to get the size of the queue
    public int size() {
        return size;  // Return the current size of the queue
    }
}

// Main class to test the queue implementation
public class QueueLinkedList {
    public static void main(String[] args) {
        // Create a new queue instance
        Queue queue = new Queue();

        // Enqueue elements into the queue
        queue.enqueue(10);  // Adds 10 to the queue
        queue.enqueue(20);  // Adds 20 to the queue
        queue.enqueue(30);  // Adds 30 to the queue

        // Display the size of the queue (should be 3)
        System.out.println("Queue size: " + queue.size());  // Output: 3

        // Dequeue elements from the queue
        System.out.println("Dequeued: " + queue.dequeue());  // Removes 10 (Output: 10)
        System.out.println("Dequeued: " + queue.dequeue());  // Removes 20 (Output: 20)

        // Peek at the front element of the queue (which is 30 now)
        System.out.println("Front element: " + queue.peek());  // Output: 30

        // Dequeue the last element (30)
        System.out.println("Dequeued: " + queue.dequeue());  // Removes 30 (Output: 30)

        // Try to dequeue from an empty queue
        System.out.println("Dequeued: " + queue.dequeue());  // Output: Queue is empty! and returns -1
    }
}
