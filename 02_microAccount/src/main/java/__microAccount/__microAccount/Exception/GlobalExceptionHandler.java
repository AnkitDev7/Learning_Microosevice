package __microAccount.__microAccount.Exception;
import __microAccount.__microAccount.Payload.ApiResponce;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponce<Map<Object,Object>>> handleGenericException(Exception exception) {

        exception.printStackTrace();

        ApiResponce<Map<Object,Object>> apiResponse =
                new ApiResponce<>(
                        "ERROR",
                        exception.getMessage(),
                        Collections.emptyMap()
                );

        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponce<Map<String, String>>> handleValidationException(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();
        for (FieldError fieldError : fieldErrors) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ApiResponce<Map<String, String>> apiResponse = new ApiResponce<>(
                "ERROR", "VALIDATION FAILED", errors
        );

        return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponce<Map<Object, Object>>> handleResourceNotFoundException(
            ResourceNotFoundException exception) {

        ApiResponce<Map<Object, Object>> apiResponse =
                new ApiResponce<>(
                        "ERROR",
                        exception.getMessage(),
                        Collections.emptyMap()
                );

        return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponce<Map<Object, Object>>> DuplicateResourceException(
            DuplicateResourceException exception) {

        ApiResponce<Map<Object, Object>> apiResponse =
                new ApiResponce<>(
                        "ERROR",
                        exception.getMessage(),
                        Collections.emptyMap()
                );

        return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmployeeServiceException.class)
    public ResponseEntity<ApiResponce<Map<Object, Object>>> handleEmployeeServiceException(
            EmployeeServiceException exception) {

        ApiResponce<Map<Object, Object>> apiResponse =
                new ApiResponce<>(
                        "ERROR",
                        exception.getMessage(),
                        Collections.emptyMap()
                );

        return new ResponseEntity<>(
                apiResponse,
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }
}
