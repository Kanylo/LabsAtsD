package Lab1_2_HashTable;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.2: Hash Table with Trapezoids ===");

        HashTable ht = new HashTable(10);
        Random rand = new Random();

        System.out.println("\nInserting 6 random trapezoids...");
        for (int i = 0; i < 6; i++) {
            // Generate some random coordinate points that form valid trapezoids
            // Let's keep it simple: parallel horizontal bases
            double x1 = rand.nextDouble() * 5;
            double y1 = rand.nextDouble() * 5;
            double base1 = 2 + rand.nextDouble() * 3;
            double base2 = 1 + rand.nextDouble() * 2;
            double height = 1 + rand.nextDouble() * 3;

            // A(x1, y1), B(x1+base1, y1), C(x1+base2, y1+height), D(x1, y1+height)
            Trapezoid t = new Trapezoid(
                x1, y1,
                x1 + base1, y1,
                x1 + base2, y1 + height,
                x1, y1 + height
            );
            ht.insert(t);
        }

        // Print table before deletion
        System.out.println("\n--- Table Before Deletion ---");
        ht.printTable();

        // Solicit user range
        double minPerim = 8.0;
        double maxPerim = 14.0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nPlease enter the perimeter range to delete elements.");
        System.out.print("Enter minimum perimeter (default " + minPerim + "): ");
        if (scanner.hasNextDouble()) {
            minPerim = scanner.nextDouble();
        }
        System.out.print("Enter maximum perimeter (default " + maxPerim + "): ");
        if (scanner.hasNextDouble()) {
            maxPerim = scanner.nextDouble();
        }

        System.out.printf("\nDeleting trapezoids with perimeter in range [%.2f, %.2f]...\n", minPerim, maxPerim);

        int deletedCount = 0;
        for (int i = 0; i < ht.getCapacity(); i++) {
            Trapezoid t = ht.get(i);
            if (t != null) {
                double perim = t.getPerimeter();
                if (perim >= minPerim && perim <= maxPerim) {
                    ht.delete(i);
                    System.out.printf("Deleted from slot [%d]: %s\n", i, t.toString());
                    deletedCount++;
                }
            }
        }

        System.out.printf("Total deleted: %d elements.\n", deletedCount);

        // Print table after deletion
        System.out.println("\n--- Table After Deletion ---");
        ht.printTable();
        scanner.close();
    }
}
