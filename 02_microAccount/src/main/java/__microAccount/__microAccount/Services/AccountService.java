package __microAccount.__microAccount.Services;
import __microAccount.__microAccount.DTO.AccountDTO;
import __microAccount.__microAccount.Entity.Account;
import __microAccount.__microAccount.Payload.ApiResponce;

import java.util.List;

public interface AccountService {
    ApiResponce<Account> saveAccount(AccountDTO accountDTO);

    ApiResponce<List<Account>> getAllAccounts();

    ApiResponce<Account> getSingleAccont(String id);
}
