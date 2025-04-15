package DomainLayer;

import java.time.LocalDateTime;
import java.util.List;

public class Delivery {
    private Time dateTime;
    private Site source;
    private List<Site> destinations;
    private Truck truck;
    private Driver driver;


    public boolean assignTruckToDelivery(Delivery delivery, Truck truck) {
        return truck.getMaxWeight() >= truck.getNetWeight();
    }

    public boolean assignDriverToDelivery(Delivery delivery, Driver driver, Truck truck) {
        return driver.getLicenseType().equals(truck.getRequiredLicenseType());
    }

    public boolean validateDelivery(Delivery delivery) {
        // example logic
        return delivery.getSource() != null && !delivery.getDestinations().isEmpty();
    }

    public void saveDelivery(Delivery delivery) {
        // save to DB or file system
    }
}