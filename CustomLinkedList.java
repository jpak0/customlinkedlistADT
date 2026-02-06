import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * CustomLinkedList - A custom implementation of a singly linked list with iterator support
 * CSC400 - Critical Thinking Assignment Module 6 (Option 1)
 *
 * This class provides basic linked list operations:
 * - Insertion (at head, at tail, at specific position)
 * - Deletion (first occurrence of data)
 * - Traversal using custom iterator
 * - Display functionality
 *
 * @author Joseph Pak
 * @version 1.0
 */
public class CustomLinkedList {
    private Node head;
    private int size;

    /**
     * Inner class representing a node in the linked list
     */
    private class Node {
        int data;
        Node next;

        /**
         * Constructor for Node
         * @param data The integer data to store in the node
         */
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    /**
     * Constructor - initializes an empty linked list
     */
    public CustomLinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Inserts a new node with the given data at the end of the list
     * Time Complexity: O(n) where n is the number of nodes
     *
     * @param data The integer data to insert
     */
    public void insert(int data) {
        Node newNode = new Node(data);

        // If list is empty, new node becomes head
        if (head == null) {
            head = newNode;
            size++;
            return;
        }

        // Traverse to the last node
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        // Insert at the end
        current.next = newNode;
        size++;
    }

    /**
     * Inserts a new node with the given data at the beginning of the list
     * Time Complexity: O(1)
     *
     * @param data The integer data to insert
     */
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /**
     * Inserts a new node with the given data at the specified position
     * Time Complexity: O(n) where n is the position
     *
     * @param data The integer data to insert
     * @param position The position to insert at (0-indexed)
     * @return true if insertion successful, false if position invalid
     */
    public boolean insertAtPosition(int data, int position) {
        // Validate position
        if (position < 0 || position > size) {
            return false;
        }

        // If inserting at head
        if (position == 0) {
            insertAtHead(data);
            return true;
        }

        Node newNode = new Node(data);
        Node current = head;

        // Traverse to the node before the insertion position
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }

        // Insert the new node
        newNode.next = current.next;
        current.next = newNode;
        size++;
        return true;
    }

    /**
     * Deletes the first occurrence of a node with the given data
     * Time Complexity: O(n) where n is the number of nodes
     *
     * @param data The data value to delete
     * @return true if deletion successful, false if data not found
     */
    public boolean delete(int data) {
        // Check if list is empty
        if (head == null) {
            return false;
        }

        // If head contains the data to delete
        if (head.data == data) {
            head = head.next;
            size--;
            return true;
        }

        // Search for the node to delete
        Node current = head;
        while (current.next != null) {
            if (current.next.data == data) {
                // Found the node, delete it
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }

        // Data not found
        return false;
    }

    /**
     * Deletes all occurrences of a node with the given data
     * Time Complexity: O(n) where n is the number of nodes
     *
     * @param data The data value to delete
     * @return number of nodes deleted
     */
    public int deleteAll(int data) {
        int deletedCount = 0;

        // Delete all occurrences from head
        while (head != null && head.data == data) {
            head = head.next;
            size--;
            deletedCount++;
        }

        // If list became empty
        if (head == null) {
            return deletedCount;
        }

        // Delete all occurrences from rest of list
        Node current = head;
        while (current.next != null) {
            if (current.next.data == data) {
                current.next = current.next.next;
                size--;
                deletedCount++;
            } else {
                current = current.next;
            }
        }

        return deletedCount;
    }

    /**
     * Searches for a value in the linked list
     * Time Complexity: O(n)
     *
     * @param data The data to search for
     * @return true if found, false otherwise
     */
    public boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the current size of the linked list
     *
     * @return number of nodes in the list
     */
    public int size() {
        return size;
    }

    /**
     * Checks if the linked list is empty
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Clears all nodes from the linked list
     */
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Displays all elements in the linked list
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Linked List: ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    /**
     * Returns an iterator for traversing the linked list
     *
     * @return Iterator<Integer> for the linked list
     */
    public Iterator<Integer> iterator() {
        return new LinkedListIterator();
    }

    /**
     * Inner class implementing Iterator interface for linked list traversal
     */
    private class LinkedListIterator implements Iterator<Integer> {
        private Node current = head;

        /**
         * Checks if there are more elements to iterate
         *
         * @return true if there is a next element, false otherwise
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }

        /**
         * Returns the next element and moves iterator to next position
         *
         * @return the next integer data value
         * @throws NoSuchElementException if no more elements exist
         */
        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the list");
            }
            int data = current.data;
            current = current.next;
            return data;
        }

        /**
         * Remove operation is not supported for this iterator
         *
         * @throws UnsupportedOperationException always
         */
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove operation not supported");
        }
    }

    /**
     * Returns a string representation of the linked list
     *
     * @return String representation of all elements
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
