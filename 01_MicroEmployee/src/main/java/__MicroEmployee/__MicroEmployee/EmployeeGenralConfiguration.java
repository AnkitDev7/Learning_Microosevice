package __MicroEmployee.__MicroEmployee;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeGenralConfiguration {

    @Bean
    ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
