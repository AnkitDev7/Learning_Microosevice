package __MicroPlot.__MicroPlot.DTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlotDTO {

    @NotBlank(message = "Area Number can not be empty or Blank")
    @Size(min = 2 , max = 35 , message = "Area Must be between 2 to 35 char")
    private String area;

    @NotBlank(message = "Colony Name can not be empty or Blank")
    @Size(min = 2 , max = 100 , message = "Colony Name Must be between 2 to 50 char")
    private String colonyName;

    @NotBlank(message = "City Name can not be empty or Blank")
    @Size(min = 2 , max = 100 , message = "City Name Must be between 2 to 50 char")
    private String cityName;

    @Min(value = 100000,message = "Pin Code must be at exactly 6 digit")
    @Max(value = 999999,message = "Pin Code must be at exactly 6 digit")
    private int pinCode;

    @NotBlank(message = "EmployeeId can not be empty or blank")
    private String employeeId;
}
