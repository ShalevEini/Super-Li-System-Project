package DomainLayer;

import java.time.LocalDateTime;
import java.util.List;

public class TransportBL {
    private Time dateTime;
    private Site source;
    private List<Site> destinations;
    private Truck truck;
    private Driver driver;


    public boolean assignTruckToTransport(TransportBL transport, TruckBL truck) {
        return truck.getMaxWeight() >= truck.getNetWeight();
    }

    public boolean assignDriverToTransport(TransportBL transport, DriverBL driver, TruckBL truck) {
        return driver.getLicenseType().equals(truck.getRequiredLicenseType());
    }

    public boolean validateTransport(TransportBL transport) {
        // example logic
        return transport.getSource() != null && !transport.getDestinations().isEmpty();
    }

    public void saveTransport(TransportBL transport) {
        // save to DB or file system
    }
}