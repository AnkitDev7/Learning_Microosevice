package __MicroPlot.__MicroPlot.Services;
import __MicroPlot.__MicroPlot.DTO.PlotDTO;
import __MicroPlot.__MicroPlot.Entity.Plot;
import __MicroPlot.__MicroPlot.PayLoad.ApiResponce;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public interface PlotService {
    ApiResponce<Plot> savePlot(PlotDTO plotDTO);

    ApiResponce<List<Plot>> getAllPlots();

//    ApiResponce<List<Plot>> getPlotsByName(String name);

    Map<String, Object> getSinglePlot(String id);

    ApiResponce<Object> deltePlot(String id);
}
