package lab.s2jh.orbita.lsqs.web.rest;

import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.Satellite;
import lab.s2jh.orbita.lsqs.service.CzmlCacheService;
import lab.s2jh.orbita.lsqs.service.SatelliteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/czml")
public class CzmlRestController{

    @Autowired
    private CzmlCacheService czmlCacheService;

    @Autowired
    private SatelliteService satelliteService;

    @RequestMapping
    public OperationResult get(@RequestParam String code) {
        Satellite satellite = satelliteService.findByCode(code);
        if (satellite == null || satellite.getDisabled()) {
            return OperationResult.buildFailureResult("该卫星不存在");
        }
        String czml = czmlCacheService.get(code);
        if (czml == null) {
            czmlCacheService.cacheAll();
            czml = czmlCacheService.get(code);
        }
        if (czml == null) {
            return OperationResult.buildFailureResult("系统维护中，请稍后再试");
        } else {
            return OperationResult.buildSuccessResult(czml);
        }
    }

}
