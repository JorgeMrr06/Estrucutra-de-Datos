package excepciones;

/**
 * Custom exception class for the BolsaGen project.
 */
public class BolsaException extends RuntimeException {

    /**
     * Constructs a new BolsaException with a null message.
     */
    public BolsaException() {
        super();
    }

    /**
     * Constructs a new BolsaException with the specified detail message.
     *
     * @param message The detail message.
     */
    public BolsaException(String message) {
        super(message);
    }
}
