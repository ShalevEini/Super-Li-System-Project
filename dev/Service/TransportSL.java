package Service;

import java.util.List;

public class TransportSL {
    private Time dateTime;
    private SiteSL source;
    private List<SiteSL> destinations;
    private TruckSL truck;
    private DriverSL driver;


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