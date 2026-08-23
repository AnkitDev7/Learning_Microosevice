package __microAccount.__microAccount.Controller;
import __microAccount.__microAccount.DTO.AccountDTO;
import __microAccount.__microAccount.Entity.Account;
import __microAccount.__microAccount.Payload.ApiResponce;
import __microAccount.__microAccount.Services.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/account")
public class AccountMainController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<ApiResponce<Account>> saveAccount(@Valid @RequestBody AccountDTO accountDTO) {
        ApiResponce<Account> savedAccountResponce = accountService.saveAccount(accountDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAccountResponce);
    }

    @GetMapping
    public ResponseEntity<ApiResponce<List<Account>>> getAllAccounts() {
        ApiResponce<List<Account>> allAccountsResponse = accountService.getAllAccounts();
        return ResponseEntity.status(HttpStatus.OK).body(allAccountsResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponce<Account>> getSingleAccount(@PathVariable String id) {
        ApiResponce<Account> singleEmployeeResponse = accountService.getSingleAccont(id);
        return ResponseEntity.status(HttpStatus.OK).body(singleEmployeeResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponce<Object>> deleteAccount(@PathVariable String id) {
        ApiResponce<Object> accountDeleteResponse = accountService.deleteSingleAccount(id);
        return ResponseEntity.status(HttpStatus.OK).body(accountDeleteResponse);
    }
}
