package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.exception.ServiceException;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.TleUtils;
import lab.s2jh.orbita.lsqs.dao.SatelliteDao;
import lab.s2jh.orbita.lsqs.entity.Satellite;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.ConnectException;
import java.util.List;

@Service
@Transactional
public class SatelliteService extends BaseService<Satellite, Long> {

    @Autowired
    private SatelliteDao satelliteDao;

    @Override
    protected SatelliteDao getEntityDao() {
        return satelliteDao;
    }

    public Satellite findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }

    public Satellite findByCode(String code) {
        return getEntityDao().findFirstByCode(code);
    }

    public List<Satellite> findAllEnabled() {
        return getEntityDao().findAllByDisabled(false);
    }

    public List<Satellite> findAll() {
        return getEntityDao().findAll();
    }

    public void updateTle() {
        List<Satellite> satellites = findAllEnabled();

        satellites.parallelStream().forEach(sat -> {
            String code = sat.getCode();

            if (StringUtils.isNotBlank(code)) {
                try {
                    List<String> tleList = TleUtils.getTleByCode(code);
                    sat.setThreeLines(tleList.toArray(new String[0]));
                    save(sat);
                } catch (ServiceException | ConnectException e) {
                    e.printStackTrace();
                }
            }
        });
    }

}
