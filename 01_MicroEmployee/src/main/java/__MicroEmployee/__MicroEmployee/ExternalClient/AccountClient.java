package __MicroEmployee.__MicroEmployee.ExternalClient;
import __MicroEmployee.__MicroEmployee.Dto.External.AccountResponse;
import __MicroEmployee.__MicroEmployee.ExternalDTO.AccountDTO;
import __MicroEmployee.__MicroEmployee.Payload.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "MICROACCOUNT")
public interface AccountClient {

    @PostMapping("/api/account")
    public ResponseEntity<ApiResponse<AccountResponse>> saveAccount(@Valid @RequestBody AccountDTO accountDTO);

    @DeleteMapping("/api/account/{id}")
    public ApiResponse<Object> deleteAccount(@PathVariable String id);
}
