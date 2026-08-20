package __MicroEmployee.__MicroEmployee.serviceIMP;
import __MicroEmployee.__MicroEmployee.Dto.EmployeeDTO;
import __MicroEmployee.__MicroEmployee.Entity.Employee;
import __MicroEmployee.__MicroEmployee.Exceptions.ResourceNotFoundException;
import __MicroEmployee.__MicroEmployee.Payload.ApiResponse;
import __MicroEmployee.__MicroEmployee.Repositry.EmployeeRepo;
import __MicroEmployee.__MicroEmployee.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
public class EmployeeServiceIMP implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ApiResponse<Employee> saveEmployee(EmployeeDTO employeeDTO) {

        Employee employeeEntity = modelMapper.map(employeeDTO, Employee.class);
        employeeEntity.setId(UUID.randomUUID().toString());
        employeeEntity.setDateTime(LocalDateTime.now().toString());

        Employee savedEmployee = employeeRepo.save(employeeEntity);
        ApiResponse<Employee> apiResponse = new ApiResponse<>("SUCESS",
                "EMPLOYEE DATA CREATED",
                savedEmployee
        );

        return apiResponse;
    }

    @Override
    public ApiResponse<List<Employee>> getAllEmployees() {

        List<Employee> allEmployees = employeeRepo.findAll();

        if (allEmployees.isEmpty()) {
            ApiResponse<List<Employee>> listApiResponse = new ApiResponse<>(
                            "SUCESS",
                            "EMPLOYEE DATA NOT FOUND",
                            allEmployees
                    );

            return listApiResponse;
        }

        ApiResponse<List<Employee>> listApiResponse = new ApiResponse<>(
                        "SUCESS",
                        "EMPLOYEE DATA FOUND",
                        allEmployees
                );

        return listApiResponse;
    }

    @Override
    public ApiResponse<Employee> getSingleEmployee(String id) {

        Employee singleEmployee = employeeRepo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException(
                        "EMPLOYEE NOT FOUND WITH ID: " + id
                )
        );

        ApiResponse<Employee> employeeApiResponse =
                new ApiResponse<>(
                        "SUCESS",
                        "SINGLE EMPLOYEE DATA FOUND",
                        singleEmployee
                );

        return employeeApiResponse;
    }
}
