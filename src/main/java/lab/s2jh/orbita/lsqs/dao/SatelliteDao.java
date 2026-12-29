package lab.s2jh.orbita.lsqs.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.lsqs.entity.Satellite;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SatelliteDao extends BaseDao<Satellite, Long> {

    Satellite findFirstByCode(String code);

    Satellite findFirstByIdAndDisabled(Long id, Boolean disabled);

    List<Satellite> findAllByDisabled(Boolean disabled);

    List<Satellite> findAll();

}