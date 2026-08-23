package __microAccount.__microAccount.Repositry;
import __microAccount.__microAccount.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepo extends JpaRepository<Account, String > {

    Optional<Account>findByAccountNo(String accNo);

    void deleteByEmployeeId(String id);
}
