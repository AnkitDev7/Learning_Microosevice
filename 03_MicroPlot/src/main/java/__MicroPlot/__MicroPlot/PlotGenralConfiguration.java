package __MicroPlot.__MicroPlot;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlotGenralConfiguration {

    @Bean
    ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
