package Lab1_1_LinearStructures;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.1: Linear Structures ===");

        // 1. Create and populate list
        DoublyLinkedList list = new DoublyLinkedList();
        String[] sampleValues = {"15", "22", "8", "31", "40", "7", "12", "19", "50", "3"};
        for (String val : sampleValues) {
            list.insertTail(val);
        }

        // 2. Create queue (capacity large enough for even elements)
        ArrayQueue queue = new ArrayQueue(10);

        System.out.println("\n--- State Before Filtering ---");
        list.print();
        queue.print();

        // 3. Find even numbers, remove from list and move to queue
        DoublyLinkedList.Node current = list.getHead();
        while (current != null) {
            DoublyLinkedList.Node nextNode = current.next; // store reference to next
            try {
                int number = Integer.parseInt(current.data);
                if (number % 2 == 0) {
                    list.remove(current);
                    queue.enqueue(number);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format: " + current.data);
            }
            current = nextNode;
        }

        System.out.println("\n--- State After Filtering (Even numbers moved to Queue) ---");
        list.print();
        queue.print();
    }
}
