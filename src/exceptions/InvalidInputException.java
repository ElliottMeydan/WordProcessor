package exceptions;

public class InvalidInputException extends StringFormatException {
    public InvalidInputException(String message) {
        super(message);
    }
}