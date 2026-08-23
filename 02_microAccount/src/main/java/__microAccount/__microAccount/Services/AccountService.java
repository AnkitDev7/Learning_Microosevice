package __microAccount.__microAccount.Services;
import __microAccount.__microAccount.DTO.AccountDTO;
import __microAccount.__microAccount.Entity.Account;
import __microAccount.__microAccount.Payload.ApiResponce;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService {
    ApiResponce<Account> saveAccount(AccountDTO accountDTO);

    ApiResponce<List<Account>> getAllAccounts();

    ApiResponce<Account> getSingleAccont(String id);

    ApiResponce<Object> deleteSingleAccount(String id);
}
