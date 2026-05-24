package Lab1_5_SearchAlgorithms;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.5: Search Algorithms ===");

        // 1. Unordered unique GPA array
        Student[] students = {
            new Student("Koval", "Ivan", 4.2, 2, "+380671112233"),    // Kyivstar
            new Student("Petruk", "Petro", 3.5, 1, "+380504445566"),   // Vodafone
            new Student("Moroz", "Anna", 4.9, 3, "+380637778899"),    // lifecell
            new Student("Melnyk", "Dmytro", 4.7, 4, "+380971234567"), // Kyivstar
            new Student("Tkach", "Olga", 3.8, 2, "+380669876543"),    // Vodafone
            new Student("Shevchuk", "Yuriy", 4.5, 3, "+380931112222")  // lifecell
        };

        System.out.println("\n--- Sorting Array by GPA for Interpolation Search ---");
        ArraySearch.sortByGpa(students);
        for (Student s : students) {
            System.out.println(s.toString());
        }

        // 2. Perform Interpolation Search
        double targetGpa = 4.7;
        System.out.printf("\n--- Interpolation Search for GPA: %.2f ---\n", targetGpa);
        int index = ArraySearch.interpolationSearch(students, targetGpa);
        if (index != -1) {
            System.out.println("Found Student: " + students[index].toString());
            System.out.println("Phone number: " + students[index].getPhoneNumber());
        } else {
            System.out.println("Student with GPA " + targetGpa + " not found.");
        }

        // 3. Build and test Treap
        System.out.println("\n--- Building randomized BST (Treap) ---");
        Treap treap = new Treap();
        for (Student s : students) {
            treap.insert(s);
        }

        // Print Treap Structure
        treap.printTreap();

        // 4. Search in Treap
        String searchOperator = "Vodafone";
        System.out.println("\n--- Searching Treap for Operator: " + searchOperator + " ---");
        Treap.Node match = treap.search(searchOperator);
        if (match != null) {
            System.out.println("Found operator match node: " + match.key);
            Treap.StudentNode curr = match.students.head;
            while (curr != null) {
                System.out.println(" - " + curr.student.getLastName() + " " + curr.student.getFirstName() + " (" + curr.student.getPhoneNumber() + ")");
                curr = curr.next;
            }
        } else {
            System.out.println("No students found with operator: " + searchOperator);
        }
    }
}
