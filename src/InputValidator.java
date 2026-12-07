import exceptions.*;
import java.util.List;


public class InputValidator {

    public static final int MAX_LENGTH = 200;

    // Prevent instantiation: all methods are static
    private InputValidator() {}

    /** Checks a single string and returns it trimmed. */
    public static String validateText(String input) throws StringFormatException {
        if (input == null || input.trim().isEmpty()) {
            throw new EmptyInputException();
        }

        String trimmed = input.trim();

        if (trimmed.length() > MAX_LENGTH) {
            throw new InvalidInputException(
                "Input is too long (" + trimmed.length() + " characters). Maximum is " + MAX_LENGTH + ".");
        }

        if (!trimmed.matches(".*[a-zA-Z].*")) {
            throw new InvalidInputException("Input must contain at least one letter.");
        }

        return trimmed;
    }

    /** Converts the user's menu entry to an int and checks it is within range. */
    public static int validateMenuChoice(String raw, int min, int max)
            throws InvalidOptionException {
        if (raw == null || raw.trim().isEmpty()) {
            throw new InvalidOptionException("Please enter a number between " + min + " and " + max + ".");
        }

        int choice;
        try {
            choice = Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidOptionException("'" + raw.trim() + "' is not a valid number.", e);
        }

        if (choice < min || choice > max) {
            throw new InvalidOptionException("Choice must be between " + min + " and " + max + ".");
        }
        return choice;
    }

    /** Checks that a batch list is not null or empty. Individual strings are checked by validateText. */
    public static void validateBatch(List<String> inputs) throws EmptyBatchException {
        if (inputs == null || inputs.isEmpty()) {
            throw new EmptyBatchException();
        }
    }
}