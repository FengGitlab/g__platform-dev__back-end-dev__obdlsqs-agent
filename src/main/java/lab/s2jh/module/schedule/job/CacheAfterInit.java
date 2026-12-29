package lab.s2jh.module.schedule.job;

import lab.s2jh.orbita.lsqs.service.CzmlCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CacheAfterInit {

    @Autowired
    CacheAfterInit(CzmlCacheService czmlCacheService) {
        new Thread(czmlCacheService::cacheAll).start();
    }

}
