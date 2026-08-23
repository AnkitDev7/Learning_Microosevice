package __MicroEmployee.__MicroEmployee.Controller;
import __MicroEmployee.__MicroEmployee.Dto.EmployeeDTO;
import __MicroEmployee.__MicroEmployee.Entity.Employee;
import __MicroEmployee.__MicroEmployee.HybridDTO.EmployeeFullDTO;
import __MicroEmployee.__MicroEmployee.Payload.ApiResponse;
import __MicroEmployee.__MicroEmployee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeMainController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> saveEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        ApiResponse<Employee> savedEmployeeResponse = employeeService.saveEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployeeResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees() {
        ApiResponse<List<Employee>> allEmployeesResponse = employeeService.getAllEmployees();
        return ResponseEntity.status(HttpStatus.OK).body(allEmployeesResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getSingleEmployees(@PathVariable String id) {
        ApiResponse<Employee> singleEmployeeResponse = employeeService.getSingleEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body(singleEmployeeResponse);
    }

    // API :- EmployeeFulData(employeeDTO,AccountDTO,PlotDTO)
    @PostMapping("/full")
    public ResponseEntity<ApiResponse<Employee>> saveFullEmployees(@Valid @RequestBody EmployeeFullDTO employeeFullDTO) {
        ApiResponse<Employee> EmployeeResponse = employeeService.getFullEmployee(employeeFullDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(EmployeeResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteFullEmployees(@PathVariable String id) {
        ApiResponse<Object> EmployeeResponse = employeeService.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(EmployeeResponse);
    }
}
