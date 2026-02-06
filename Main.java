import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner;

/**
 * Main - Test driver for CustomLinkedList implementation
 * CSC400 - Critical Thinking Assignment Module 6 (Option 1)
 *
 * Demonstrates functionality of CustomLinkedList including:
 * - Reading integer data from a text file
 * - Insertion operations
 * - Deletion operations
 * - Iterator-based traversal
 * - Various list operations
 *
 * @author Joseph Pak
 * @version 1.0
 */
public class Main {

    /**
     * Main method - Entry point for the program
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        printHeader();

        // Test 1: Basic operations with manual input
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 1: BASIC OPERATIONS - MANUAL INPUT");
        System.out.println("=".repeat(70));
        testBasicOperations();

        // Test 2: File I/O operations
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 2: FILE I/O OPERATIONS");
        System.out.println("=".repeat(70));
        testFileIO();

        // Test 3: Iterator functionality
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 3: ITERATOR FUNCTIONALITY");
        System.out.println("=".repeat(70));
        testIterator();

        // Test 4: Deletion operations
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 4: DELETION OPERATIONS");
        System.out.println("=".repeat(70));
        testDeletion();

        // Test 5: Advanced operations
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 5: ADVANCED OPERATIONS");
        System.out.println("=".repeat(70));
        testAdvancedOperations();

        printFooter();
    }

    /**
     * Prints the program header
     */
    private static void printHeader() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║           CUSTOM LINKEDLIST WITH ITERATOR                      ║");
        System.out.println("║           CSC400 - Critical Thinking Module 6                  ║");
        System.out.println("║                                                                ║");
        System.out.println("║           Author: Joseph Pak                                   ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Prints the program footer
     */
    private static void printFooter() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║              ALL TESTS COMPLETED SUCCESSFULLY!                 ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Test 1: Basic operations with manual insertion
     */
    private static void testBasicOperations() {
        CustomLinkedList linkedList = new CustomLinkedList();

        System.out.println("\n1. Creating empty linked list...");
        System.out.println("   List is empty: " + linkedList.isEmpty());
        System.out.println("   List size: " + linkedList.size());

        System.out.println("\n2. Inserting elements: 10, 20, 30, 40, 50");
        linkedList.insert(10);
        linkedList.insert(20);
        linkedList.insert(30);
        linkedList.insert(40);
        linkedList.insert(50);

        System.out.println("   List size: " + linkedList.size());
        System.out.print("   ");
        linkedList.display();

        System.out.println("\n3. Inserting at head: 5");
        linkedList.insertAtHead(5);
        System.out.print("   ");
        linkedList.display();

        System.out.println("\n4. Inserting at position 3: 25");
        linkedList.insertAtPosition(25, 3);
        System.out.print("   ");
        linkedList.display();

        System.out.println("\n5. Searching for values:");
        System.out.println("   Contains 30? " + linkedList.contains(30));
        System.out.println("   Contains 100? " + linkedList.contains(100));

        System.out.println("\n6. Final list state:");
        System.out.println("   " + linkedList.toString());
        System.out.println("   Size: " + linkedList.size());
    }

    /**
     * Test 2: File I/O operations - reads integers from file
     */
    private static void testFileIO() {
        CustomLinkedList linkedList = new CustomLinkedList();
        String filename = "numbers.txt";

        System.out.println("\n1. Reading integers from file: " + filename);

        try {
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file);

            int count = 0;
            System.out.print("   Numbers read: ");

            while (fileScanner.hasNextInt()) {
                int num = fileScanner.nextInt();
                linkedList.insert(num);
                System.out.print(num + " ");
                count++;
            }

            fileScanner.close();
            System.out.println("\n   Total numbers read: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("   ERROR: File '" + filename + "' not found.");
            System.out.println("   Creating sample data instead...");

            // Create sample data if file not found
            int[] sampleData = {15, 23, 8, 42, 16, 31, 4, 19, 27, 11};
            System.out.print("   Sample data: ");
            for (int num : sampleData) {
                linkedList.insert(num);
                System.out.print(num + " ");
            }
            System.out.println();
        }

        System.out.println("\n2. Displaying linked list from file data:");
        System.out.print("   ");
        linkedList.display();

        System.out.println("\n3. List statistics:");
        System.out.println("   Size: " + linkedList.size());
        System.out.println("   Empty: " + linkedList.isEmpty());
    }

    /**
     * Test 3: Iterator functionality demonstration
     */
    private static void testIterator() {
        CustomLinkedList linkedList = new CustomLinkedList();

        System.out.println("\n1. Creating list with elements: 1, 2, 3, 4, 5");
        linkedList.insert(1);
        linkedList.insert(2);
        linkedList.insert(3);
        linkedList.insert(4);
        linkedList.insert(5);

        System.out.println("\n2. Iterating using custom iterator:");
        System.out.print("   Elements: ");
        Iterator<Integer> iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        System.out.println("\n3. Iterating with enhanced for-loop (using iterator):");
        System.out.print("   Elements: ");
        for (Integer value : (Iterable<Integer>) linkedList::iterator) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.println("\n4. Processing elements using iterator:");
        iterator = linkedList.iterator();
        int sum = 0;
        int count = 0;
        System.out.print("   Processing: ");
        while (iterator.hasNext()) {
            int value = iterator.next();
            sum += value;
            count++;
            System.out.print(value + (iterator.hasNext() ? " + " : " = " + sum));
        }
        System.out.println("\n   Sum: " + sum);
        System.out.println("   Count: " + count);
        System.out.println("   Average: " + (double) sum / count);
    }

    /**
     * Test 4: Deletion operations
     */
    private static void testDeletion() {
        CustomLinkedList linkedList = new CustomLinkedList();

        System.out.println("\n1. Creating list with elements: 10, 20, 30, 20, 40, 20, 50");
        linkedList.insert(10);
        linkedList.insert(20);
        linkedList.insert(30);
        linkedList.insert(20);
        linkedList.insert(40);
        linkedList.insert(20);
        linkedList.insert(50);

        System.out.print("   Initial list: ");
        linkedList.display();

        System.out.println("\n2. Deleting first occurrence of 20:");
        boolean deleted = linkedList.delete(20);
        System.out.println("   Deletion successful: " + deleted);
        System.out.print("   Updated list: ");
        linkedList.display();

        System.out.println("\n3. Deleting all occurrences of 20:");
        int deletedCount = linkedList.deleteAll(20);
        System.out.println("   Number of nodes deleted: " + deletedCount);
        System.out.print("   Updated list: ");
        linkedList.display();

        System.out.println("\n4. Attempting to delete non-existent element (100):");
        deleted = linkedList.delete(100);
        System.out.println("   Deletion successful: " + deleted);
        System.out.print("   List unchanged: ");
        linkedList.display();

        System.out.println("\n5. Deleting head element (10):");
        deleted = linkedList.delete(10);
        System.out.println("   Deletion successful: " + deleted);
        System.out.print("   Updated list: ");
        linkedList.display();
    }

    /**
     * Test 5: Advanced operations
     */
    private static void testAdvancedOperations() {
        CustomLinkedList linkedList = new CustomLinkedList();

        System.out.println("\n1. Testing insertAtPosition at various positions:");
        linkedList.insert(10);
        linkedList.insert(30);
        linkedList.insert(50);
        System.out.print("   Initial: ");
        linkedList.display();

        linkedList.insertAtPosition(20, 1);
        System.out.print("   After insert 20 at position 1: ");
        linkedList.display();

        linkedList.insertAtPosition(40, 3);
        System.out.print("   After insert 40 at position 3: ");
        linkedList.display();

        linkedList.insertAtPosition(5, 0);
        System.out.print("   After insert 5 at position 0 (head): ");
        linkedList.display();

        System.out.println("\n2. Testing clear operation:");
        System.out.println("   Size before clear: " + linkedList.size());
        linkedList.clear();
        System.out.println("   Size after clear: " + linkedList.size());
        System.out.println("   Is empty: " + linkedList.isEmpty());
        System.out.print("   ");
        linkedList.display();

        System.out.println("\n3. Testing with large dataset:");
        System.out.print("   Inserting 100 elements... ");
        for (int i = 1; i <= 100; i++) {
            linkedList.insert(i);
        }
        System.out.println("Done!");
        System.out.println("   List size: " + linkedList.size());

        System.out.print("   First 10 elements using iterator: ");
        Iterator<Integer> iterator = linkedList.iterator();
        for (int i = 0; i < 10 && iterator.hasNext(); i++) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println("...");

        System.out.println("\n4. Performance test - Iterating through all 100 elements:");
        long startTime = System.nanoTime();
        iterator = linkedList.iterator();
        int count = 0;
        while (iterator.hasNext()) {
            iterator.next();
            count++;
        }
        long endTime = System.nanoTime();
        System.out.println("   Elements iterated: " + count);
        System.out.println("   Time taken: " + (endTime - startTime) + " nanoseconds");
    }
}
