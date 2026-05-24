package Lab1_6_AlgorithmAnalysis;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 1.6: Hash Table Empirical Performance Analysis ===");

        int[] sizes = {100, 10000, 1000000};
        double loadFactor = 0.70;

        System.out.println("\nRunning search time benchmarks at 70% load factor (in nanoseconds)...");
        System.out.println("+-------------+---------------------+---------------------+");
        System.out.println("| Size (N)    | Avg Linear Probing  | Avg Quadratic Prob. |");
        System.out.println("+-------------+---------------------+---------------------+");

        for (int n : sizes) {
            LinearProbingHashTable lpTable = new LinearProbingHashTable(n);
            QuadraticProbingHashTable qpTable = new QuadraticProbingHashTable(n);
            int elementsToInsert = (int) (n * loadFactor);

            // Populate tables with identical random keys
            Random rand = new Random(42); // Seed for fair comparison
            int[] insertedKeys = new int[elementsToInsert];
            for (int i = 0; i < elementsToInsert; i++) {
                int key = rand.nextInt(100 * n);
                insertedKeys[i] = key;
                lpTable.insert(key);
                qpTable.insert(key);
            }

            // Benchmark 1000 searches
            int searchCount = Math.min(1000, elementsToInsert);
            long totalLpTime = 0;
            long totalQpTime = 0;

            for (int i = 0; i < searchCount; i++) {
                // Alternating between present and random potentially absent keys
                int searchKey = (i % 2 == 0) ? insertedKeys[i] : rand.nextInt(100 * n);

                // Linear Probing Search Benchmark
                long start = System.nanoTime();
                lpTable.search(searchKey);
                totalLpTime += (System.nanoTime() - start);

                // Quadratic Probing Search Benchmark
                start = System.nanoTime();
                qpTable.search(searchKey);
                totalQpTime += (System.nanoTime() - start);
            }

            double avgLp = (double) totalLpTime / searchCount;
            double avgQp = (double) totalQpTime / searchCount;

            System.out.printf("| %-11d | %-19.2f | %-19.2f |\n", n, avgLp, avgQp);
        }
        System.out.println("+-------------+---------------------+---------------------+");

        // --- Best and Worst Case Analysis for N = 10,000 ---
        int size = 10000;
        int elements = (int) (size * loadFactor); // 7000 elements

        System.out.println("\n--- Best vs. Worst Case Scenario Benchmarks (N = 10,000) ---");

        // 1. BEST CASE: Zero collisions (keys map directly to unique home buckets)
        LinearProbingHashTable bestLp = new LinearProbingHashTable(size);
        QuadraticProbingHashTable bestQp = new QuadraticProbingHashTable(size);
        for (int i = 0; i < elements; i++) {
            bestLp.insert(i); // Key i hashes to bucket i
            bestQp.insert(i);
        }

        // 2. WORST CASE: Extreme collision clustering (all keys hash to home bucket 0)
        LinearProbingHashTable worstLp = new LinearProbingHashTable(size);
        QuadraticProbingHashTable worstQp = new QuadraticProbingHashTable(size);
        for (int i = 0; i < elements; i++) {
            int key = i * size; // Key hashes to index 0
            worstLp.insert(key);
            worstQp.insert(key);
        }

        // Benchmark Searches
        long bestLpTime = 0, bestQpTime = 0;
        long worstLpTime = 0, worstQpTime = 0;

        int benchmarkCount = 500;

        // Best Case Searches (searching for present keys)
        for (int i = 0; i < benchmarkCount; i++) {
            int searchKey = i; 
            long start = System.nanoTime();
            bestLp.search(searchKey);
            bestLpTime += (System.nanoTime() - start);

            start = System.nanoTime();
            bestQp.search(searchKey);
            bestQpTime += (System.nanoTime() - start);
        }

        // Worst Case Searches (searching for key mapping to 0 that is not present or present)
        for (int i = 0; i < benchmarkCount; i++) {
            // Search for key mapping to 0
            int searchKey = (i * size) + (size / 2); // maps to 0, not present
            long start = System.nanoTime();
            worstLp.search(searchKey);
            worstLpTime += (System.nanoTime() - start);

            start = System.nanoTime();
            worstQp.search(searchKey);
            worstQpTime += (System.nanoTime() - start);
        }

        System.out.println("\nAverage search times (N = 10,000, 500 operations) in nanoseconds:");
        System.out.println("+-------------------+---------------------+---------------------+");
        System.out.println("| Scenario          | Linear Probing      | Quadratic Probing   |");
        System.out.println("+-------------------+---------------------+---------------------+");
        System.out.printf("| Best Case (0 coll)| %-19.2f | %-19.2f |\n", (double) bestLpTime / benchmarkCount, (double) bestQpTime / benchmarkCount);
        System.out.printf("| Worst Case (clust)| %-19.2f | %-19.2f |\n", (double) worstLpTime / benchmarkCount, (double) worstQpTime / benchmarkCount);
        System.out.println("+-------------------+---------------------+---------------------+");
        System.out.println("\nResults are ready to be plotted in Excel!");
    }
}
