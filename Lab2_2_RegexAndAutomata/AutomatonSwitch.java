package Lab2_2_RegexAndAutomata;

public class AutomatonSwitch {
    // Validates if the given word matches the regex (\d+E)+\d
    public static boolean validate(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }

        int state = 0; // Initial state

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            switch (state) {
                case 0:
                    if (Character.isDigit(c)) {
                        state = 1;
                    } else {
                        return false; // Invalid transition
                    }
                    break;

                case 1:
                    if (Character.isDigit(c)) {
                        state = 1; // Stay in state 1
                    } else if (c == 'E') {
                        state = 2;
                    } else {
                        return false;
                    }
                    break;

                case 2:
                    if (Character.isDigit(c)) {
                        state = 3;
                    } else {
                        return false;
                    }
                    break;

                case 3:
                    if (Character.isDigit(c)) {
                        state = 3; // Stay in state 3 (more digits)
                    } else if (c == 'E') {
                        state = 2; // Loop back for (\d+E)+
                    } else {
                        return false;
                    }
                    break;

                default:
                    return false;
            }
        }

        // Accepting state is State 3
        return state == 3;
    }
}
