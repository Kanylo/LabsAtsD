package Lab2_2_RegexAndAutomata;

public class AutomatonTable {
    // Transition table: T[state][input_class]
    // Input classes: 0 = digit, 1 = 'E', 2 = other
    private static final int[][] T = {
        { 1, -1, -1 }, // State 0
        { 1,  2, -1 }, // State 1
        { 3, -1, -1 }, // State 2
        { 3,  2, -1 }  // State 3 (Accepting)
    };

    private static int getInputClass(char c) {
        if (Character.isDigit(c)) {
            return 0;
        } else if (c == 'E') {
            return 1;
        } else {
            return 2;
        }
    }

    public static boolean validate(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }

        int state = 0; // Initial state

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            int inputClass = getInputClass(c);

            state = T[state][inputClass];

            if (state == -1) {
                return false; // Trapped in dead state
            }
        }

        // Accepting state is State 3
        return state == 3;
    }
}
