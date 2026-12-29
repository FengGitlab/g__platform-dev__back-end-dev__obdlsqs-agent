package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.orbita.lsqs.czml.util.CzmlGenerator;
import lab.s2jh.orbita.lsqs.entity.Satellite;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.ServletContext;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CzmlCacheService {

    private Map<String, String> cache = new HashMap<>();

    @Autowired
    private SatelliteService satelliteService;

    @Autowired
    private ServletContext servletContext;

    public void cacheAll() {
        List<Satellite> satellites = satelliteService.findAll();

        for (Satellite satellite : satellites) {
            try {
                String rootDir = servletContext.getRealPath("");
                if (StringUtils.isBlank(satellite.getModelImgPath()) || !new File(rootDir + satellite.getModelImgPath()).exists()) {
                    throw new IOException("卫星缺少模型图片：" + satellite.getCode());
                }
                String czml = CzmlGenerator.generate(
                        satellite.getThreeLines(), satellite.getName(), rootDir + satellite.getModelImgPath()
                );
                cache.put(satellite.getCode(), czml);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public String get(String code) {
        return cache.get(code);
    }

}
