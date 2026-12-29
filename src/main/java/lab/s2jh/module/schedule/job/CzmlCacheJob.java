package lab.s2jh.module.schedule.job;

import lab.s2jh.module.schedule.BaseQuartzJobBean;
import lab.s2jh.orbita.lsqs.service.CzmlCacheService;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;

public class CzmlCacheJob extends BaseQuartzJobBean {

    @Autowired
    private CzmlCacheService czmlCacheService;

    @Override
    protected String executeInternalBiz(JobExecutionContext context) {
        czmlCacheService.cacheAll();
        return null;
    }

}
