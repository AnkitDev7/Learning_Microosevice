package __microAccount.__microAccount.Payload;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ApiResponce<T> {

    private String status;
    private String message;
    private T data;

}
