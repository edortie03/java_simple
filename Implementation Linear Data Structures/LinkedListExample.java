class Node {
    int data;  // Data to store in the node
    Node next; // Reference to the next node

    // Constructor to create a new node with given data
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head; // Reference to the first node in the list

    // Add a node at the end of the list
    public void append(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode; // If the list is empty, set new node as head
            return;
        }
        Node current = head;
        while (current.next != null) current = current.next; // Traverse to the last node
        current.next = newNode; // Add the new node at the end
    }

    // Add a node at the beginning of the list
    public void prepend(int data) {
        Node newNode = new Node(data);
        newNode.next = head; // New node points to the current head
        head = newNode; // Set new node as the head
    }

    // Delete the first node with the given value
    public void deleteValue(int data) {
        if (head == null) return; // If the list is empty, return
        if (head.data == data) {
            head = head.next; // If the head is to be deleted, move the head to the next node
            return;
        }
        Node current = head;
        while (current.next != null && current.next.data != data) 
            current = current.next; // Traverse until the node to be deleted is found
        if (current.next != null) 
            current.next = current.next.next; // Bypass the node to be deleted
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty."); // If the list is empty
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> "); // Print the current node's data
            current = current.next; // Move to the next node
        }
        System.out.println("null"); // End of the list
    }

    // Search for a value in the list
    public boolean search(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) return true; // If the data is found, return true
            current = current.next; // Move to the next node
        }
        return false; // Return false if data is not found
    }
}

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList(); // Create a new linked list
        list.append(10); // Add 10 to the list
        list.append(20); // Add 20 to the list
        list.append(30); // Add 30 to the list
        list.append(40); // Add 40 to the list
        System.out.println("Linked List:");
        list.display(); // Display the list
        
        list.prepend(5); // Add 5 at the beginning of the list
        System.out.println("After prepending 5:");
        list.display(); // Display the updated list
        
        list.deleteValue(20); // Delete the node with value 20
        System.out.println("After deleting 20:");
        list.display(); // Display the updated list
        
        System.out.println("Is 30 in the list? " + list.search(30)); // Search for 30 in the list
        System.out.println("Is 50 in the list? " + list.search(50)); // Search for 50 in the list
    }
}
