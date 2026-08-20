package __MicroPlot.__MicroPlot.Exception;

public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException() {
        super("Resource not found Exception");
    }

    public ResourceNotFoundException(String customMessage) {
        super(customMessage);
    }
}
