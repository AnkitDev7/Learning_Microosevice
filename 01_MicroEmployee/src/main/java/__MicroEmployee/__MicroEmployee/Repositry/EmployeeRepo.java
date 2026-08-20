package __MicroEmployee.__MicroEmployee.Repositry;
import __MicroEmployee.__MicroEmployee.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, String> {

}
