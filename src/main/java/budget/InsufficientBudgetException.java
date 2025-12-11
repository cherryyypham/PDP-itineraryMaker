package budget;

/**
 * The type Insufficient budget exception.
 */
public class InsufficientBudgetException extends RuntimeException {
    /**
     * Instantiates a new Insufficient budget exception.
     *
     * @param message the message
     */
    public InsufficientBudgetException(String message) {
        super(message);
    }
}