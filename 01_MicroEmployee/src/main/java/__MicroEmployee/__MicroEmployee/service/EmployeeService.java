package __MicroEmployee.__MicroEmployee.service;
import __MicroEmployee.__MicroEmployee.Dto.EmployeeDTO;
import __MicroEmployee.__MicroEmployee.Entity.Employee;
import __MicroEmployee.__MicroEmployee.Payload.ApiResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {

    ApiResponse<Employee> saveEmployee(EmployeeDTO employeeDTO);

    ApiResponse<List<Employee>> getAllEmployees();

    ApiResponse<Employee> getSingleEmployee(String id);
}
