package __microAccount.__microAccount.Exception;

public class DuplicateResourceException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DuplicateResourceException() {
        super("DUPLICATE RESOURCE EXCEPTION");
    }

    public DuplicateResourceException(String customMessage) {
        super(customMessage);
    }
}
