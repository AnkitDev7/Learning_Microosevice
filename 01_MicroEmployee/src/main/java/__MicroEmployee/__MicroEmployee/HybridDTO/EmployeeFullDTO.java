package __MicroEmployee.__MicroEmployee.HybridDTO;
import __MicroEmployee.__MicroEmployee.Dto.EmployeeDTO;
import __MicroEmployee.__MicroEmployee.ExternalDTO.AccountDTO;
import __MicroEmployee.__MicroEmployee.ExternalDTO.PlotDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeFullDTO {

    @Valid
    @NotNull
    private EmployeeDTO employeeDTO;

    @Valid
    @NotNull
    private AccountDTO accountDTO;

    @Valid
    @NotNull
    private PlotDTO plotDTO;

}
