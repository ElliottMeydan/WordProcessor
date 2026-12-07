package exceptions;

public class InvalidOptionException extends StringFormatException {
    public InvalidOptionException(String message) {
        super(message);
    }

    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}