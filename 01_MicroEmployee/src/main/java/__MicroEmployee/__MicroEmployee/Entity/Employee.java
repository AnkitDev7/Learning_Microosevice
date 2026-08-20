package __MicroEmployee.__MicroEmployee.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {

    @Id
    private String id;

    @Column(length = 30)
    private String name;

    private String address;

    private double salary;

    private String dateTime;
}
