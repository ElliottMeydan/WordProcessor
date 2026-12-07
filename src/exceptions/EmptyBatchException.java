package exceptions;

public class EmptyBatchException extends StringFormatException {
    public EmptyBatchException() {
        super("No strings were provided for batch conversion.");
    }
}