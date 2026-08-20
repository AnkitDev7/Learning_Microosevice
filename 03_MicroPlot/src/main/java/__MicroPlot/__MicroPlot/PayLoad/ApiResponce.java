package __MicroPlot.__MicroPlot.PayLoad;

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
