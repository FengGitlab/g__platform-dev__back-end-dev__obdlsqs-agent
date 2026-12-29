package lab.s2jh.orbita.lsqs.czml.writers.label;

import cesiumlanguagewriter.CesiumHorizontalOrigin;

import java.awt.*;

public interface LabelInfoProvider {

    String getFontProperty();

    CesiumHorizontalOrigin getHorizontalOriginProperty();

    double getOutlineWidthProperty();

    String getTextProperty();

    boolean getShowProperty();

    double getPixelOffsetXProperty();

    double getPixelOffsetYProperty();

    Color getFillColor();

}
