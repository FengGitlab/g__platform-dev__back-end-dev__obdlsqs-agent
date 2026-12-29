package lab.s2jh.orbita.lsqs.czml.writers.position;

import java.util.Date;

/**
 * Interface to be implemented which provides ECI coordinates at a given time.
 */
public interface PositionInfoProvider {

    Date getStartDate();

    Date getEndDate();

    int getTimeStep();

    double getX(Date date);

    double getY(Date date);

    double getZ(Date date);

}
