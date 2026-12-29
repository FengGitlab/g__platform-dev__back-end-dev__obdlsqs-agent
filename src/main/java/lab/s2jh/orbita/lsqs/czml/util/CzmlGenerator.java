package lab.s2jh.orbita.lsqs.czml.util;

import cesiumlanguagewriter.CesiumOutputStream;
import cesiumlanguagewriter.CesiumStreamWriter;
import gov.sandia.phoenix.elements.tle.TLE;
import gov.sandia.phoenix.propagators.sgp4.WGS84;
import lab.s2jh.orbita.lsqs.czml.writers.billboard.BillboardWriter;
import lab.s2jh.orbita.lsqs.czml.writers.billboard.DefaultBillboardInfoProvider;
import lab.s2jh.orbita.lsqs.czml.writers.label.DefaultLabelInfoProvider;
import lab.s2jh.orbita.lsqs.czml.writers.label.LabelWriter;
import lab.s2jh.orbita.lsqs.czml.writers.packet.DocumentPacketInfoProvider;
import lab.s2jh.orbita.lsqs.czml.writers.packet.DocumentPacketWriter;
import lab.s2jh.orbita.lsqs.czml.writers.packet.SatellitePacketWriter;
import lab.s2jh.orbita.lsqs.czml.writers.path.SatellitePathWriter;
import lab.s2jh.orbita.lsqs.czml.writers.path.TlePathInfoProvider;
import lab.s2jh.orbita.lsqs.czml.writers.position.SatellitePositionWriter;
import lab.s2jh.orbita.lsqs.czml.writers.position.TlePositionProvider;
import scala.Some;

import java.awt.*;
import java.io.StringWriter;
import java.util.Date;

public class CzmlGenerator {

    public static String generate(String[] tleLines, String name, String model) {

        StringWriter stringWriter = new StringWriter();

        CesiumOutputStream cesiumOutputStream = new CesiumOutputStream(stringWriter);
        cesiumOutputStream.setPrettyFormatting(true);
        cesiumOutputStream.writeStartSequence();
        CesiumStreamWriter cesiumStreamWriter = new CesiumStreamWriter();

        //WRITE REQUIRED CZML DOCUMENT PACKET
        DocumentPacketWriter documentPacketWriter = new DocumentPacketWriter();
        documentPacketWriter.setPacketInfoProvider(new DocumentPacketInfoProvider());
        documentPacketWriter.writePacket(cesiumStreamWriter, cesiumOutputStream);

        //generate values for the next 24 hours
        Date startDate = new Date();
        Date endDate = new Date(startDate.getTime() + (1000 * 60 * 60 * 24));

        String packetId = tleLines[0];
        String tleLine1 = tleLines[1];
        String tleLine2 = tleLines[2];
        TLE tle = new TLE(new Some<>(name), tleLine1, tleLine2, WGS84.getInstance());

        //Configure Label Writer
        LabelWriter labelWriter = new LabelWriter();
        DefaultLabelInfoProvider defaultLabelInfoProvider = new DefaultLabelInfoProvider();
        defaultLabelInfoProvider.setTextProperty(name);
        defaultLabelInfoProvider.setFontProperty("0.2rem sans-serif");
        defaultLabelInfoProvider.setFillColor(Color.GREEN);
        labelWriter.setLabelInfoProvider(defaultLabelInfoProvider);

        //Configure Billboard Writer
        BillboardWriter billboardWriter = new BillboardWriter();
        DefaultBillboardInfoProvider defaultBillboardInfoProvider = new DefaultBillboardInfoProvider(model);
        defaultBillboardInfoProvider.setScaleProperty(2);
        billboardWriter.setBillboardInfoProvider(defaultBillboardInfoProvider);

        //Configure Position Writer
        SatellitePositionWriter satellitePositionWriter = new SatellitePositionWriter();
        TlePositionProvider tlePositionProvider = new TlePositionProvider();
        tlePositionProvider.setTle(tle);
        tlePositionProvider.setStartDate(startDate);
        tlePositionProvider.setEndDate(endDate);
        tlePositionProvider.setTimeStep(100);
        satellitePositionWriter.setPositionProvider(tlePositionProvider);

        //Configure Path Writer
        SatellitePathWriter satelliteOrbitWriter = new SatellitePathWriter();
        TlePathInfoProvider tlePathInfoProvider = new TlePathInfoProvider();
        tlePathInfoProvider.setTle(tle);
        tlePathInfoProvider.setStartDate(startDate);
        tlePathInfoProvider.setWidthProperty(1.0);
        tlePathInfoProvider.setResolutionProperty(100.0);
        tlePathInfoProvider.setColorProperty(Color.RED);
        tlePathInfoProvider.setShowProperty(true);
        satelliteOrbitWriter.setPathInfoProvider(tlePathInfoProvider);

        //Write Satellite Packet
        SatellitePacketWriter satellitePacketWriter = new SatellitePacketWriter();
        satellitePacketWriter.setId(packetId);
        satellitePacketWriter.setLabelWriter(labelWriter);
        satellitePacketWriter.setBillboardWriter(billboardWriter);
        satellitePacketWriter.setSatellitePositionWriter(satellitePositionWriter);
        satellitePacketWriter.setSatellitePathWriter(satelliteOrbitWriter);
        satellitePacketWriter.writePacket(cesiumStreamWriter, cesiumOutputStream);

        cesiumOutputStream.writeEndSequence();

        return stringWriter.toString();
    }

}
