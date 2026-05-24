package Lab2_2_RegexAndAutomata;

import java.io.*;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 2.2: Regex and Automata Theory ===");

        String folderPath = "/home/dandakarp/Work/Work/MyPrograms/Java Programs/Labs/Lab2_2_RegexAndAutomata/";
        String fileName = folderPath + "input_regex.txt";

        // 1. Create a sample text file
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Here are some test words: 123*E456, invalidWord, 7*E89, 99*E, *E8, 45*E99.");
            writer.println("Delimiter test: 1E2%3E4E5+invalid_9E8E7E6_88+12E34E5%123E");
            System.out.println("Created test file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }

        // 2. RegEx Match: Words consisting of two parts of digits, separated by *E
        System.out.println("\n--- Part 1: RegEx Search (\\b\\d+\\*E\\d+\\b) in File ---");
        Pattern pattern = Pattern.compile("\\b\\d+\\*E\\d+\\b");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    System.out.printf("Found match: \"%s\" on line %d at [%d-%d]\n",
                            matcher.group(), lineNum, matcher.start(), matcher.end());
                }
                lineNum++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // 3. Switch Automaton check
        System.out.println("\n--- Part 2: Hardcoded Switch-based DFA ((\\d+E)+\\d) ---");
        String testWord = "1E2E3"; // default test word

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word to validate (default \"" + testWord + "\"): ");
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                testWord = input;
            }
        }

        boolean switchResult = AutomatonSwitch.validate(testWord);
        System.out.printf("Validation of \"%s\": %s\n", testWord, switchResult ? "VALID" : "INVALID");

        // 4. Table Automaton check (reading words split by %, +, _)
        System.out.println("\n--- Part 3: Table-driven DFA ((\\d+E)+\\d) on File Words ---");
        System.out.println("Reading text from file, splitting by delimiters: '%', '+', '_'");

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split by %, +, _ and whitespace to extract words
                String[] words = line.split("[%+_\\s]+");
                for (String word : words) {
                    // Clean word from basic punctuation at end for cleaner parsing
                    word = word.replaceAll("[.,;!?]$", "");
                    if (word.isEmpty()) continue;

                    boolean isValid = AutomatonTable.validate(word);
                    // Print validation details for words containing E or digits to keep output focused
                    if (word.contains("E") || word.matches(".*\\d.*")) {
                        System.out.printf("Word: %-15s | Table DFA: %s\n", word, isValid ? "VALID" : "INVALID");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        scanner.close();
    }
}
