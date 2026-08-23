package __MicroPlot.__MicroPlot.ExternalClient;
import __MicroPlot.__MicroPlot.DTO.External.EmployeeResponcse;
import __MicroPlot.__MicroPlot.PayLoad.ApiResponce;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/*@FeignClient(
        name = "MicroEmployee",
        url = "http://localhost:8081/api/employees/"
)
 */

@FeignClient("MICROEMPLOYEE")
public interface EmployeeClient {

    @GetMapping("/api/employees/{id}")
    public ApiResponce<EmployeeResponcse> getSingleEmployees(@PathVariable String id);

}
