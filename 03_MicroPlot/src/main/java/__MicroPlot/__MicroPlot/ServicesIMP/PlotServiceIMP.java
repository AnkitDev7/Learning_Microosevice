package __MicroPlot.__MicroPlot.ServicesIMP;
import __MicroPlot.__MicroPlot.DTO.PlotDTO;
import __MicroPlot.__MicroPlot.Entity.Plot;
import __MicroPlot.__MicroPlot.Exception.ResourceNotFoundException;
import __MicroPlot.__MicroPlot.ExternalClient.EmployeeClient;
import __MicroPlot.__MicroPlot.PayLoad.ApiResponce;
import __MicroPlot.__MicroPlot.Repositries.PlotRepo;
import __MicroPlot.__MicroPlot.Services.PlotService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class PlotServiceIMP implements PlotService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PlotRepo plotRepo;

    @Autowired
    private EmployeeClient employeeClient;

    @Override
    public ApiResponce<Plot> savePlot(PlotDTO plotDTO) {

        // Cheak if Employee id is present or not
        employeeClient.getSingleEmployees(plotDTO.getEmployeeId());

        Plot plot = modelMapper.map(plotDTO, Plot.class);
        plot.setId(UUID.randomUUID().toString());
        plot.setDateTime(LocalDateTime.now().toString());

        Plot savedPlot = plotRepo.save(plot);

        ApiResponce<Plot> plotApiResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "PLOTS DATA CREATED",
                        savedPlot
                );

        return plotApiResponce ;
    }

    @Override
    public ApiResponce<List<Plot>> getAllPlots() {
        List<Plot> allPlot = plotRepo.findAll();

        if(allPlot.isEmpty()){
            ApiResponce<List<Plot>> plotApiResponce =
                    new ApiResponce<>(
                            "SUCESS",
                            "PLOT DATA NOT FOUND",
                            allPlot
                    );
        }

        ApiResponce<List<Plot>> listAllPlotResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "PLOT DATA FOUND",
                        allPlot
                );

        return listAllPlotResponce;
    }

    @Override
    public Map<String, Object> getSinglePlot(String id) {
        Plot SinglePlot = plotRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Plot NOT FOUND With ID:" + id)
                );

/*        ApiResponce<Plot> plotApiResponce =
                new ApiResponce<>(
                        "SUCESS",
                        "PLOT DATA FOUND",
                        SinglePlot
                );
*/

        Map<String,Object> map = new HashMap<>();
        map.put("Status","SUCCESS");
        map.put("message","Single Plot DATA FOUND");
        map.put("data",SinglePlot);

        return map;
    }

    @Override
    @Transactional
    public ApiResponce<Object> deltePlot(String id) {
        plotRepo.deleteByEmployeeId(id);

        ApiResponce<Object> singleApiResponce = new ApiResponce<>(
                "SUCESS",
                "PLOT DATA DELETED",
                Collections.emptyMap()
        );
        return singleApiResponce;
    }
}
