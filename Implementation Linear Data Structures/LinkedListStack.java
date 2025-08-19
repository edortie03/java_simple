class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {
    private Node top;  // Top of the stack
    private int size;  // Keeps track of the size of the stack

    public Stack() {
        top = null;
        size = 0;  // Initialize size to 0
    }

    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;  // Increase the size each time a new element is added
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        int poppedData = top.data;
        top = top.next;
        size--;  // Decrease the size each time an element is removed
        return poppedData;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        Node current = top;
        System.out.print("Stack: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Size method to return the current size of the stack
    public int size() {
        return size;
    }
}

public class LinkedListStack {
    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        System.out.println("Peek: " + stack.peek());

        System.out.println("Popped: " + stack.pop());
        stack.display();

        System.out.println("Popped: " + stack.pop());
        stack.display();

        System.out.println("Is stack empty? " + stack.isEmpty());
        
        // Displaying the size of the stack
        System.out.println("Stack size: " + stack.size());
    }
}
