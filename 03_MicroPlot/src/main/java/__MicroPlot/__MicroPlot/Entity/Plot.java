package __MicroPlot.__MicroPlot.Entity;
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
public class Plot {
    @Id
    private String id;

    @Column(length = 35)
    private String area;

    @Column(length = 105)
    private String colonyName;

    @Column(length = 105)
    private String cityName;

    private int pinCode;
    private String dateTime;

    private String employeeId;
}
