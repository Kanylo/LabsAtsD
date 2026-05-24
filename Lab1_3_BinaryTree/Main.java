package Lab1_3_BinaryTree;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.3: Binary Search Tree of Students ===");

        BinaryTree tree = new BinaryTree();

        // 1. Populate tree
        // Node key is ID (student card number)
        // Let's insert in a way that the BST stays relatively balanced
        tree.insert(new Student("Kovalenko", 3, 50, 4.8, "Україна")); // Target 1
        tree.insert(new Student("Shevchenko", 2, 30, 4.2, "Україна"));
        tree.insert(new Student("Bondarenko", 3, 70, 4.6, "Україна")); // Target 2
        tree.insert(new Student("Tkachenko", 4, 20, 3.8, "Україна"));
        tree.insert(new Student("Moroz", 1, 40, 4.9, "Польща"));
        tree.insert(new Student("Boyko", 3, 60, 4.1, "Україна"));      // No (GPA <= 4.5)
        tree.insert(new Student("Petrenko", 3, 80, 4.7, "Німеччина"));  // No (Not Ukraine)
        tree.insert(new Student("Lysenko", 3, 10, 4.9, "Україна"));  // Target 3

        System.out.println("\n--- BST Level-Order Traversal Before Deletion ---");
        tree.printBFS();

        // 2. Perform deletion of third year excellent Ukrainian students
        tree.deleteMatching();

        System.out.println("\n--- BST Level-Order Traversal After Deletion ---");
        tree.printBFS();
    }
}
