package Service;

import java.time.LocalDateTime;
import java.util.List;

public class TransportSL {
    private LocalDateTime dateTime;
    private SiteSL source;
    private List<SiteSL> destinations;
    private TruckSL truck;
    private DriverSL driver;


    public TransportSL(LocalDateTime dateTime, TruckSL truck, DriverSL driver,
                     SiteSL source, List<SiteSL> destinations) {
        this.dateTime = dateTime;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = destinations;
    }
    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    public TruckSL getTruck() {
        return truck;
    }
    public void setTruck(TruckSL truck) {
        this.truck = truck;
    }
    public DriverSL getDriver() {
        return driver;
    }
    public void setDriver(DriverSL driver) {
        this.driver = driver;
    }
    public SiteSL getSource() {
        return source;
    }
    public void setSource(SiteSL source) {
        this.source = source;
    }
    public List<SiteSL> getDestinations() {
        return destinations;
    }
    public void setDestinations(List<SiteSL> destinations) {
        this.destinations = destinations;
    }
    public void addDestination(SiteSL destination) {
        this.destinations.add(destination);
    }

    public void updateTruck(TruckSL newTruck) {
        this.truck = newTruck;
    }
    public void updateDestinations(List<SiteSL> newDestinations) {
        this.destinations = newDestinations;
    }


    public boolean assignTruckToTransport(TransportSL transport, TruckSL truck) {
        return truck.getMaxWeight() >= truck.getNetWeight();
    }

    public boolean assignDriverToTransport(TransportSL transport, DriverSL driver, TruckSL truck) {
        return driver.getLicenseType().equals(truck.getRequiredLicenseType());
    }

    public boolean validateTransport(TransportSL transport) {
        // example logic
        return transport.getSource() != null && !transport.getDestinations().isEmpty();
    }


    public void saveTransport(TransportSL transport) {
        // save to DB or file system
    }
}