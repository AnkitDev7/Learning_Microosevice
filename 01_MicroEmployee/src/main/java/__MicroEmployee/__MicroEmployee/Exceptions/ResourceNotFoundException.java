package __MicroEmployee.__MicroEmployee.Exceptions;

public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException() {
        super("Resource not found Exception");
    }

    public ResourceNotFoundException(String customMessage) {
        super(customMessage);
    }
}
