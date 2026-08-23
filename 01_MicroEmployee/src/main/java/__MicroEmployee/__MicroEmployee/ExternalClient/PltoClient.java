package __MicroEmployee.__MicroEmployee.ExternalClient;
import __MicroEmployee.__MicroEmployee.ExternalDTO.PlotDTO;
import __MicroEmployee.__MicroEmployee.Payload.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "MICROPLOT")
public interface PltoClient {

    @PostMapping("/api/plots")
    public ResponseEntity<ApiResponse<PlotDTO>> savePlot(@Valid @RequestBody PlotDTO plotDTO);

    @DeleteMapping("/api/plots/{id}")
    public ApiResponse<Object> deletePlot(@PathVariable String id);

}
