package lab.s2jh.orbita.lsqs.czml.writers.label;

import cesiumlanguagewriter.CesiumHorizontalOrigin;

import java.awt.*;

public class DefaultLabelInfoProvider implements LabelInfoProvider {

    private String fontProperty;
    private CesiumHorizontalOrigin horizontalOriginProperty;
    private double outlineWidthProperty;
    private String textProperty;
    private boolean showProperty;
    private double pixelOffsetXProperty;
    private double pixelOffsetYProperty;
    private Color fillColor;

    public DefaultLabelInfoProvider() {
        this.fontProperty = "Arial 12pt";
        this.horizontalOriginProperty = CesiumHorizontalOrigin.LEFT;
        this.outlineWidthProperty = 2.0;
        this.textProperty = "Satellite";
        this.showProperty = true;
        this.pixelOffsetXProperty = 15;
        this.pixelOffsetYProperty = 0;
        this.fillColor = Color.RED;
    }

    @Override
    public String getFontProperty() {
        return fontProperty;
    }

    public void setFontProperty(String fontProperty) {
        this.fontProperty = fontProperty;
    }

    public CesiumHorizontalOrigin getHorizontalOriginProperty() {
        return horizontalOriginProperty;
    }

    public void setHorizontalOriginProperty(CesiumHorizontalOrigin horizontalOriginProperty) {
        this.horizontalOriginProperty = horizontalOriginProperty;
    }

    @Override
    public double getOutlineWidthProperty() {
        return outlineWidthProperty;
    }

    public void setOutlineWidthProperty(double outlineWidthProperty) {
        this.outlineWidthProperty = outlineWidthProperty;
    }

    @Override
    public String getTextProperty() {
        return textProperty;
    }

    public void setTextProperty(String textProperty) {
        this.textProperty = textProperty;
    }

    @Override
    public boolean getShowProperty() {
        return showProperty;
    }

    public void setShowProperty(boolean showProperty) {
        this.showProperty = showProperty;
    }

    @Override
    public double getPixelOffsetXProperty() {
        return pixelOffsetXProperty;
    }

    public void setPixelOffsetXProperty(double pixelOffsetXProperty) {
        this.pixelOffsetXProperty = pixelOffsetXProperty;
    }

    @Override
    public double getPixelOffsetYProperty() {
        return pixelOffsetYProperty;
    }

    @Override
    public Color getFillColor() {
        return fillColor;
    }

    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }

    public void setPixelOffsetYProperty(double pixelOffsetYProperty) {
        this.pixelOffsetYProperty = pixelOffsetYProperty;
    }
}
