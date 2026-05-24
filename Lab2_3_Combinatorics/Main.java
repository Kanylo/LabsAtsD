package Lab2_3_Combinatorics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
    private static int combinationCount = 0;
    private static long passwordCount = 0;
    private static PrintWriter fileWriter;

    public static void main(String[] args) {
        System.out.println("=== Lab 2.3: Combinatorial Algorithms ===");

        String folderPath = "/home/dandakarp/Work/Work/MyPrograms/Java Programs/Labs/Lab2_3_Combinatorics/";
        String outputFileName = folderPath + "output.txt";

        // ==========================================
        // Part 1: Combinations without repetitions C(15, 3)
        // ==========================================
        System.out.println("\n--- Part 1: Generating combinations C(15, 3) without repetitions ---");
        int n = 15;
        int k = 3;

        try {
            fileWriter = new PrintWriter(new FileWriter(outputFileName));
            fileWriter.println("=== Combinations C(15, 3) without repetitions ===");

            int[] combination = new int[k];
            generateCombinations(1, n, 0, combination);

            fileWriter.close();
            System.out.println("Successfully generated combinations and saved to: " + outputFileName);
            System.out.printf("Total combinations C(%d, %d) generated: %d (Expected: 455)\n", n, k, combinationCount);
        } catch (IOException e) {
            System.out.println("Error writing combinations to file: " + e.getMessage());
        }

        // ==========================================
        // Part 2: Placements with repetitions A'(6, 8)
        // ==========================================
        System.out.println("\n--- Part 2: Generating placements with repetitions A'(6, 8) ---");
        char[] vowels = {'A', 'E', 'I', 'O', 'U', 'Y'};
        int passwordLength = 8;

        System.out.println("Vowels set: {A, E, I, O, U, Y} (Size: 6)");
        System.out.println("Password length: 8");

        // We count the total and print first 10 and last 10 passwords as a sample
        // to avoid console flood (total is 6^8 = 1,679,616!)
        System.out.println("\nSampling first 10 generated passwords:");
        char[] tempPassword = new char[passwordLength];
        generatePasswords(vowels, 0, tempPassword);

        System.out.printf("\nTotal placements with repetitions A'(6, 8) counted: %d (Expected: 1679616)\n", passwordCount);
    }

    // Recursive generator for C(n, k)
    private static void generateCombinations(int start, int n, int depth, int[] combination) {
        if (depth == combination.length) {
            combinationCount++;
            // Format combination as: Student1, Student2, Student3
            String combStr = String.format("Team %-3d: [Student %02d, Student %02d, Student %02d]",
                    combinationCount, combination[0], combination[1], combination[2]);

            // Save to file
            fileWriter.println(combStr);

            // Print first few to console as preview
            if (combinationCount <= 10) {
                System.out.println(combStr);
            } else if (combinationCount == 11) {
                System.out.println("...");
            }
            return;
        }

        for (int i = start; i <= n; i++) {
            combination[depth] = i;
            generateCombinations(i + 1, n, depth + 1, combination);
        }
    }

    // Recursive generator for passwords (placements with repetitions)
    private static void generatePasswords(char[] vowels, int depth, char[] password) {
        if (depth == password.length) {
            passwordCount++;
            // Print a sample of first 10 passwords
            if (passwordCount <= 10) {
                System.out.printf("Password %-3d: %s\n", passwordCount, new String(password));
            }
            return;
        }

        for (int i = 0; i < vowels.length; i++) {
            password[depth] = vowels[i];
            generatePasswords(vowels, depth + 1, password);
        }
    }
}
