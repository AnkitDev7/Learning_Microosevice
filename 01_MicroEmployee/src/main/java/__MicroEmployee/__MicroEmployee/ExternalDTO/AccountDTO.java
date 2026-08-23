package __MicroEmployee.__MicroEmployee.ExternalDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AccountDTO {

    @NotBlank(message = "Account Number can not be empty or Blank")
    @Pattern(regexp = "\\d{16}",message = "Account Number must be exactly 16 digits")
    private String accountNo;

    @NotBlank(message = "Bank Name can not be empty or blank")
    @Size(min = 2 , max = 50 , message = "Bank Name Must be between 2 to 50 char")
    private String bankName;

    @NotBlank(message = "IFSC can not be empty ")
    private String ifscCode;

    @NotBlank(message = "Address Name can not be empty or blank")
    @Size(min = 2 , max = 500 , message = "Address Name Must be between 2 to 50 char")
    private String address;

    @NotBlank(message = "EmployeeId can not be empty or blank")
    private String employeeId;

}
