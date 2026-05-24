package Lab1_5_SearchAlgorithms;

import java.util.Random;

public class Treap {
    // Custom singly linked list for students with the same operator
    public static class StudentNode {
        public Student student;
        public StudentNode next;
        public StudentNode(Student student) {
            this.student = student;
        }
    }

    public static class StudentList {
        public StudentNode head;

        public void add(Student s) {
            StudentNode newNode = new StudentNode(s);
            if (head == null) {
                head = newNode;
            } else {
                StudentNode curr = head;
                while (curr.next != null) {
                    curr = curr.next;
                }
                curr.next = newNode;
            }
        }
    }

    public static class Node {
        public String key; // Operator name
        public int priority;
        public StudentList students;
        public Node left, right;

        public Node(String key, int priority) {
            this.key = key;
            this.priority = priority;
            this.students = new StudentList();
            this.left = this.right = null;
        }
    }

    private Node root;
    private Random rand;

    public Treap() {
        this.root = null;
        this.rand = new Random();
    }

    // Rotations
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        return x; // New root
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        return y; // New root
    }

    public void insert(Student student) {
        String key = student.getMobileOperator();
        int priority = rand.nextInt(1000); // random priority
        root = insertRec(root, key, student, priority);
    }

    private Node insertRec(Node node, String key, Student student, int priority) {
        if (node == null) {
            Node newNode = new Node(key, priority);
            newNode.students.add(student);
            return newNode;
        }

        int cmp = key.compareToIgnoreCase(node.key);
        if (cmp < 0) {
            node.left = insertRec(node.left, key, student, priority);
            // Rotations to maintain max heap property of priorities
            if (node.left.priority > node.priority) {
                node = rotateRight(node);
            }
        } else if (cmp > 0) {
            node.right = insertRec(node.right, key, student, priority);
            if (node.right.priority > node.priority) {
                node = rotateLeft(node);
            }
        } else {
            // Operator already exists in Treap, just append student to list
            node.students.add(student);
        }
        return node;
    }

    public Node search(String operator) {
        return searchRec(root, operator);
    }

    private Node searchRec(Node node, String operator) {
        if (node == null) {
            return null;
        }
        int cmp = operator.compareToIgnoreCase(node.key);
        if (cmp == 0) {
            return node;
        }
        return cmp < 0 ? searchRec(node.left, operator) : searchRec(node.right, operator);
    }

    public void printTreap() {
        System.out.println("================= TREAP STRUCTURE =================");
        printTreapRec(root, 0);
        System.out.println("===================================================");
    }

    private void printTreapRec(Node node, int space) {
        if (node == null) return;

        space += 10;
        printTreapRec(node.right, space);

        System.out.println();
        for (int i = 10; i < space; i++) System.out.print(" ");
        System.out.println(node.key + " (p:" + node.priority + ")");

        printTreapRec(node.left, space);
    }
}
