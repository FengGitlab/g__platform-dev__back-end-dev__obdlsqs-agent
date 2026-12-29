package lab.s2jh.module.schedule.job;

import lab.s2jh.module.schedule.BaseQuartzJobBean;
import lab.s2jh.orbita.lsqs.service.SatelliteService;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;

public class CardResource extends BaseQuartzJobBean {

	@Autowired
	private SatelliteService satelliteService;

	@Override
	protected String executeInternalBiz(JobExecutionContext context) {
		satelliteService.updateTle();
		return null;
	}

}
