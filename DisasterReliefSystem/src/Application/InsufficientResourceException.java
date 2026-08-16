package Application;

public class InsufficientResourceException extends Exception {
    private static final long serialVersionUID = 1L;

	public InsufficientResourceException(String message) {
        super(message);
    }
}