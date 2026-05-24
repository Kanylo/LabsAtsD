package Lab1_1_LinearStructures;

public class DoublyLinkedList {
    public static class Node {
        public String data;
        public Node prev;
        public Node next;

        public Node(String data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void insertTail(String value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void remove(Node node) {
        if (node == null) return;

        if (node == head) {
            head = node.next;
        }
        if (node == tail) {
            tail = node.prev;
        }

        if (node.prev != null) {
            node.prev.next = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        }

        node.prev = null;
        node.next = null;
    }

    public Node getHead() {
        return head;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("List: [empty]");
            return;
        }
        System.out.print("List: ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
