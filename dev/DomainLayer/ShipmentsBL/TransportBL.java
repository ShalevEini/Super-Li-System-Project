package DomainLayer.ShipmentsBL;

import DomainLayer.WorkersBL.DriverBL;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransportBL {
    private LocalDateTime dateTime;
    private String truckLicensePlate;
    private String driverName;
    private SiteBL source;
    private List<TransportDocumentBL> destinations;
    private double shipmentWeight;

    public TransportBL(LocalDateTime date, String truck, String driver, SiteBL source, List<TransportDocumentBL> destinations, double currentWeight) {
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverName = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
    }

    public TransportBL(TransportModel transport) {
        this.dateTime = transport.getDateTime();
        this.truckLicensePlate = transport.getTruck();
        this.driverName = transport.getDriver();
        this.source = new SiteBL(transport.getSource());
        this.destinations = new ArrayList<>();
        for (TransportDocumentModel destination : transport.getDestinations()) {
            destinations.add(new TransportDocumentBL(destination));
        }
        this.shipmentWeight = transport.getShipmentWeight();
    }

    public double getShipmentWeight() {
        return shipmentWeight;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getTruck() {
        return truckLicensePlate;
    }

    public String getDriverName() {
        return driverName;
    }

    public SiteBL getSource() {
        return source;
    }

    public List<TransportDocumentBL> getDestinations() {
        return destinations;
    }

    public void addDestination(TransportDocumentBL destination) {
        this.destinations.add(destination);
    }

    public double getTransportWeight() {
        double weight = 0;
        for (TransportDocumentBL destination : destinations) {
            weight += destination.getItemTotalWeight();
        }
        return weight;
    }
}
