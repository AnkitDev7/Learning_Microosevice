package __MicroEmployee.__MicroEmployee.Dto.External;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlotResponce {
    private String id;
    private String area;
    private String colonyName;
    private String cityName;
    private int pinCode;
    private String dateTime;
    private String employeeId;
}
