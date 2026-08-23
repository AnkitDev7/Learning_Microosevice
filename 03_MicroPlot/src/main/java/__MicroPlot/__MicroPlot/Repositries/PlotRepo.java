package __MicroPlot.__MicroPlot.Repositries;
import __MicroPlot.__MicroPlot.Entity.Plot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public interface PlotRepo extends JpaRepository<Plot, String> {

    void deleteByEmployeeId(String id);
}
