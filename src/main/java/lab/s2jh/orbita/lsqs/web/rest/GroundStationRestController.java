package lab.s2jh.orbita.lsqs.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.service.GroundStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ground-station")
public class GroundStationRestController {

    @Autowired
    private GroundStationService groundStationService;

    @GetMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult get(@RequestParam(required = false) Long id) {
        if (id != null) {
            return OperationResult.buildSuccessResult(groundStationService.findEnabledOne(id));
        } else {
            return OperationResult.buildSuccessResult(groundStationService.findAllEnabled());
        }
    }

}
