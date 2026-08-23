package __MicroEmployee.__MicroEmployee.Dto.External;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {

    private String id;
    private String accountNo;
    private String bankName;
    private String ifscCode;
    private String address;
    private String dateTime;
    private String employeeId;
}
