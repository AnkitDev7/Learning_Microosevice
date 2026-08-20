package __microAccount.__microAccount.ServiceIMP;
import __microAccount.__microAccount.DTO.AccountDTO;
import __microAccount.__microAccount.DTO.External.EmployeeResponcse;
import __microAccount.__microAccount.Entity.Account;
import __microAccount.__microAccount.Exception.DuplicateResourceException;
import __microAccount.__microAccount.Exception.ResourceNotFoundException;
import __microAccount.__microAccount.Payload.ApiResponce;
import __microAccount.__microAccount.Repositry.AccountRepo;
import __microAccount.__microAccount.Services.AccountService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AccountSeviceIMP implements AccountService {

    @Autowired
    private AccountRepo accountRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public ApiResponce<Account> saveAccount(AccountDTO accountDTO){

        // Cheak if accNo is already exists
       if (accountRepo.findByAccountNo(accountDTO.getAccountNo()).isPresent()){
           throw new DuplicateResourceException("ACCOUNT NUMBER ALREADY EXISTS:"+ accountDTO
                   .getAccountNo()
           );
       }

       // Stop Default exception handling behaviout
        restTemplate.setErrorHandler(new DefaultResponseErrorHandler(){
            @Override
            protected boolean hasError(HttpStatusCode statusCode) {
                return false;
            }
        });

       // Cheak employee id is not present
        ResponseEntity<ApiResponce<EmployeeResponcse>> response = restTemplate.exchange(
                "http://localhost:8081/api/employees/" + accountDTO.getEmployeeId(),
                HttpMethod.GET,
                null, //POST BECAUSE THIS REQ IS NOT POST
                new ParameterizedTypeReference<ApiResponce<EmployeeResponcse>>() {

                }
        );

        ApiResponce<EmployeeResponcse> employeeApiResponse = response.getBody();

        if (employeeApiResponse == null
                || !"SUCESS".equalsIgnoreCase(employeeApiResponse.getStatus())
                || employeeApiResponse.getData() == null) {

            throw new ResourceNotFoundException(
                    "EMPLOYEE NOT FOUND WITH ID: " + accountDTO.getEmployeeId()
            );
        }

        Account account = modelMapper.map(accountDTO, Account.class);
        account.setId(UUID.randomUUID().toString());
        account.setDateTime(LocalDateTime.now().toString());

        Account savedAccount = accountRepo.save(account);

        ApiResponce<Account> accountApiResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "EMPLOYEE DATA CREATED",
                        savedAccount
                );

        return accountApiResponce ;
    }


    @Override
    public ApiResponce<List<Account>> getAllAccounts() {

        List<Account> allAccount = accountRepo.findAll();

        if(allAccount.isEmpty()){
            ApiResponce<List<Account>> accountApiResponce =
                    new ApiResponce<>(
                            "SUCESS",
                            "ACCOUNT DATA NOT FOUND",
                            allAccount
                    );
        }

        ApiResponce<List<Account>> listAllAccountResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "ACCOUNT DATA FOUND",
                        allAccount
                );

        return listAllAccountResponce;
    }


    @Override
    public ApiResponce<Account> getSingleAccont(String id) {
        Account SingleAccount = accountRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "ACCOUNT NOT FOUND With ID:" + id)
                );

        ApiResponce<Account> accountApiResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "ACCOUNT DATA FOUND",
                        SingleAccount
                );

        return accountApiResponce;
    }
}
