package __microAccount.__microAccount.DTO.External;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponcse {

    private String id;

    private String name;

    private String address;

    private Double salary;

    private String dateTime;
}
