package __microAccount.__microAccount.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Account {

    @Id
    private String id;

    @Column(unique = true)
    private String accountNo;

    private String bankName;
    private String ifscCode;
    private String address;
    private String dateTime;

    private String employeeId;

}
