package Service;

import java.time.LocalDateTime;
import java.util.List;

public class TransportSL {
    private Time dateTime;
    private Site source;
    private List<Site> destinations;
    private Truck truck;
    private Driver driver;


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


    public void saveTransport(Transport transport) {
        // save to DB or file system
    }
}