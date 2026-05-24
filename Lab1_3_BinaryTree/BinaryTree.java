package Lab1_3_BinaryTree;

public class BinaryTree {
    private Node root;

    // Custom Queue class for BFS level-order traversal
    private static class Queue {
        private static class QNode {
            Node treeNode;
            QNode next;
            QNode(Node treeNode) {
                this.treeNode = treeNode;
            }
        }
        private QNode head, tail;

        void enqueue(Node node) {
            if (node == null) return;
            QNode qNode = new QNode(node);
            if (tail == null) {
                head = tail = qNode;
            } else {
                tail.next = qNode;
                tail = qNode;
            }
        }

        Node dequeue() {
            if (head == null) return null;
            Node res = head.treeNode;
            head = head.next;
            if (head == null) {
                tail = null;
            }
            return res;
        }

        boolean isEmpty() {
            return head == null;
        }
    }

    // Custom List class to collect IDs for deletion without java.util
    private static class IdList {
        private static class ListNode {
            int id;
            ListNode next;
            ListNode(int id) { this.id = id; }
        }
        private ListNode head;

        void add(int id) {
            ListNode newNode = new ListNode(id);
            if (head == null) {
                head = newNode;
            } else {
                ListNode curr = head;
                while (curr.next != null) {
                    curr = curr.next;
                }
                curr.next = newNode;
            }
        }
    }

    public void insert(Student student) {
        root = insertRec(root, student);
    }

    private Node insertRec(Node current, Student student) {
        if (current == null) {
            return new Node(student);
        }
        if (student.getId() < current.data.getId()) {
            current.left = insertRec(current.left, student);
        } else if (student.getId() > current.data.getId()) {
            current.right = insertRec(current.right, student);
        }
        // If ID is equal, do nothing (unique keys)
        return current;
    }

    public void printBFS() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        Queue q = new Queue();
        q.enqueue(root);

        System.out.println("+--------------+--------+-------+-----+-------------+");
        System.out.println("| Last Name    | Course | ID    | GPA | Citizenship |");
        System.out.println("+--------------+--------+-------+-----+-------------+");

        while (!q.isEmpty()) {
            Node curr = q.dequeue();
            Student s = curr.data;
            System.out.printf("| %-12s | %-6d | %-5d | %-3.2f| %-11s |\n",
                    s.getLastName(), s.getCourse(), s.getId(), s.getGpa(), s.getCitizenship());

            if (curr.left != null) q.enqueue(curr.left);
            if (curr.right != null) q.enqueue(curr.right);
        }
        System.out.println("+--------------+--------+-------+-----+-------------+");
    }

    // Collect IDs of students matching criteria
    public IdList findMatchingStudents() {
        IdList idList = new IdList();
        findMatchingStudentsRec(root, idList);
        return idList;
    }

    private void findMatchingStudentsRec(Node node, IdList idList) {
        if (node == null) return;
        // Check criteria
        Student s = node.data;
        if (s.getCourse() == 3 && s.getGpa() > 4.5 && "Україна".equalsIgnoreCase(s.getCitizenship())) {
            idList.add(s.getId());
        }
        findMatchingStudentsRec(node.left, idList);
        findMatchingStudentsRec(node.right, idList);
    }

    // Delete node by student ticket ID
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node current, int id) {
        if (current == null) {
            return null;
        }

        if (id < current.data.getId()) {
            current.left = deleteRec(current.left, id);
        } else if (id > current.data.getId()) {
            current.right = deleteRec(current.right, id);
        } else {
            // Found node to delete!
            
            // Case 1: No child or 1 child
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }

            // Case 2: Two children
            // Get inorder successor (smallest key in right subtree)
            current.data = minValue(current.right);

            // Delete the successor
            current.right = deleteRec(current.right, current.data.getId());
        }
        return current;
    }

    private Student minValue(Node root) {
        Student minV = root.data;
        while (root.left != null) {
            minV = root.left.data;
            root = root.left;
        }
        return minV;
    }

    // Standard helper to delete all matching students
    public void deleteMatching() {
        IdList list = findMatchingStudents();
        IdList.ListNode curr = list.head;
        if (curr == null) {
            System.out.println("No matching students found to delete.");
            return;
        }
        System.out.println("\nDeleting students who match the criteria...");
        while (curr != null) {
            System.out.println("Deleting student ID: " + curr.id);
            delete(curr.id);
            curr = curr.next;
        }
    }
}
