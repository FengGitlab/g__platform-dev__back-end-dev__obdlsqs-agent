package lab.s2jh.orbita.lsqs.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.lsqs.entity.GroundStation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroundStationDao extends BaseDao<GroundStation, Long> {

    GroundStation findFirstByIdAndDisabled(Long id, Boolean disabled);

    List<GroundStation> findAllByDisabled(Boolean disabled);

}