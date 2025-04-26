package DomainLayer.ShipmentsBL;

import DomainLayer.WorkersBL.DriverBL;

import java.time.LocalDateTime;
import java.util.List;

public class TransportBL {
    private LocalDateTime dateTime;
    private TruckBL truck;
    private DriverBL driver;
    private SiteBL source;
    private List<TransportDocumentBL> destinations;
    private double currentWeight;

    public TransportBL(LocalDateTime date, TruckBL truck, DriverBL driver, SiteBL source, List<TransportDocumentBL> destinations, double currentWeight) {
        this.dateTime = date;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = destinations;
        this.currentWeight = currentWeight;
    }

    public TransportBL(TransportBL transport) {
        this.dateTime = transport.getDateTime();
        this.truck = new TruckBL(transport.getTruck());
        this.driver = new DriverBL(transport.getDriver());
        this.source = new SiteBL(transport.getSource());
        this.destinations = List.copyOf(transport.getDestinations());
        this.currentWeight = transport.getCurrentWeight();
    }

    public double getCurrentWeight() {
        return currentWeight;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public TruckBL getTruck() {
        return truck;
    }

    public DriverBL getDriver() {
        return driver;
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
