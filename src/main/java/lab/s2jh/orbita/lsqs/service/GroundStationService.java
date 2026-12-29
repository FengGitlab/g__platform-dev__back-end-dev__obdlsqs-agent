package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.orbita.lsqs.dao.GroundStationDao;
import lab.s2jh.orbita.lsqs.entity.GroundStation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GroundStationService extends BaseService<GroundStation, Long>{
    
    @Autowired
    private GroundStationDao groundStationDao;

    @Override
    protected GroundStationDao getEntityDao() {
        return groundStationDao;
    }

    public GroundStation findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }

    public List<GroundStation> findAllEnabled() {
        return getEntityDao().findAllByDisabled(false);
    }

}
