package lab.s2jh.orbita.lsqs.czml.writers.billboard;

import cesiumlanguagewriter.CesiumImageFormat;
import cesiumlanguagewriter.CesiumResource;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DefaultBillboardInfoProvider implements BillboardInfoProvider {

    private CesiumResource imageProperty;
    private String imageReferenceString;
    private boolean showProperty;
    private double scaleProperty;

    public DefaultBillboardInfoProvider(String modelPath) {

        try {
            InputStream inputStream = new FileInputStream(new File(modelPath));
            this.imageProperty = CesiumResource.fromStream(inputStream, CesiumImageFormat.PNG);
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.showProperty = true;
        this.scaleProperty = .15;
    }


    @Override
    public String getImageReferenceString() {
        return imageReferenceString;
    }

    public void setImageReferenceString(String imageReferenceString) {
        this.imageReferenceString = imageReferenceString;
    }

    public boolean getShowProperty() {
        return showProperty;
    }

    public void setShowProperty(boolean showProperty) {
        this.showProperty = showProperty;
    }

    @Override
    public double getScaleProperty() {
        return scaleProperty;
    }

    public void setScaleProperty(double scaleProperty) {
        this.scaleProperty = scaleProperty;
    }

    @Override
    public CesiumResource getImageProperty() {
        return imageProperty;
    }

    public void setImageProperty(CesiumResource imageProperty) {
        this.imageProperty = imageProperty;
    }
}
