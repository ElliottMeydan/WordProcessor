package exceptions;

public class EmptyInputException extends StringFormatException {
    public EmptyInputException() {
        super("Input cannot be empty. Please enter some text.");
    }
}