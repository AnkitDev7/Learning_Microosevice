package __MicroPlot.__MicroPlot.Controller;
import __MicroPlot.__MicroPlot.DTO.PlotDTO;
import __MicroPlot.__MicroPlot.Entity.Plot;
import __MicroPlot.__MicroPlot.PayLoad.ApiResponce;
import __MicroPlot.__MicroPlot.Services.PlotService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plots")
public class PlotMainController {

    @Autowired
    private PlotService plotService;

    @PostMapping
    public ResponseEntity<ApiResponce<Plot>> savePlot(@Valid @RequestBody PlotDTO plotDTO) {
        ApiResponce<Plot> savedPlotResponce = plotService.savePlot(plotDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPlotResponce);
    }

    @GetMapping
    public ResponseEntity<ApiResponce<List<Plot>>> getAllPlots() {
        ApiResponce<List<Plot>> allPlotsResponse = plotService.getAllPlots();
        return ResponseEntity.status(HttpStatus.OK).body(allPlotsResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> getSinglePlot(@PathVariable String id) {
        Map<String, Object> singlePlot = plotService.getSinglePlot(id);
        return ResponseEntity.status(HttpStatus.OK).body(singlePlot);
    }

/*    @GetMapping("/{id}")
    public ResponseEntity<ApiResponce<Plot>> getSingleAccount(@PathVariable String id) {
        ApiResponce<Plot> singleEmployeeResponse = plotService.getSinglePlot(id);
        return ResponseEntity.status(HttpStatus.OK).body(singleEmployeeResponse);
    }

 */

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponce<Object>> deletePlot(@PathVariable String id) {
        ApiResponce<Object> singleEmployeeResponse = plotService.deltePlot(id);
        return ResponseEntity.status(HttpStatus.OK).body(singleEmployeeResponse);
    }

}
