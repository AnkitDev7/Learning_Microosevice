package __microAccount.__microAccount.ExternalClient;
import __microAccount.__microAccount.DTO.External.EmployeeResponcse;
import __microAccount.__microAccount.Payload.ApiResponce;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/*@FeignClient(
        name = "MicroEmployee",
        url = "http://localhost:8081/api/employees/"
)
 */

@FeignClient(name = "MICROEMPLOYEE")
public interface EmployeeClient {

    @GetMapping("/api/employees/{id}")
    public ApiResponce<EmployeeResponcse> getSingleEmployees(@PathVariable String id);
}
