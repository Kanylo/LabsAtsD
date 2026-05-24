package Lab1_4_SortingAlgorithms;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.4: Sorting Algorithms ===");

        // 1. Create a sample array of students
        Student[] original = {
            new Student("Koval", "Ivan", "KN-21", "Lvivska", "Lviv"),
            new Student("Petruk", "Petro", "KN-22", "Kyivska", "Kyiv"),
            new Student("Moroz", "Anna", "KN-21", "Lvivska", "Brody"),
            new Student("Melnyk", "Dmytro", "KN-23", "Odeska", "Odesa"),
            new Student("Tkach", "Olga", "KN-22", "Kyivska", "Boryspil"),
            new Student("Shevchuk", "Yuriy", "KN-21", "Odeska", "Izmail"),
            new Student("Zaharchuk", "Olena", "KN-23", "Kharkivska", "Kharkiv")
        };

        // Helper to print array
        printStudents("Original Array", original);

        // --- Test Selection Sort ---
        Student[] selectionArr = cloneArray(original);
        Sorter.selectionSort(selectionArr);
        printStudents("After Selection Sort (by Region)", selectionArr);

        // --- Test Index Sort ---
        System.out.println("\n--- Testing Index Sort (by Region, then City) ---");
        int[] sortedIndices = Sorter.indexSort(original);
        System.out.println("Sorted indices map: ");
        for (int idx : sortedIndices) {
            System.out.print(idx + " ");
        }
        System.out.println();
        System.out.println("Displaying elements using sorted indices map:");
        for (int idx : sortedIndices) {
            System.out.println(original[idx].toString());
        }

        // --- Test Merge Sort ---
        Student[] mergeArr = cloneArray(original);
        Sorter.mergeSort(mergeArr);
        printStudents("After Top-down Merge Sort (by Region)", mergeArr);
    }

    private static Student[] cloneArray(Student[] src) {
        Student[] dest = new Student[src.length];
        System.arraycopy(src, 0, dest, 0, src.length);
        return dest;
    }

    private static void printStudents(String title, Student[] arr) {
        System.out.println("\n--- " + title + " ---");
        for (Student s : arr) {
            System.out.println(s.toString());
        }
    }
}
