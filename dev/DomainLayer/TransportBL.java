package DomainLayer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class TransportBL {
    private LocalDateTime dateTime;
    private SiteBL source;
    private List<SiteBL> destinations;
    private TruckBL truck;
    private DriverBL driver;
    private double actualWeight;
    private List<String> itemIds;
    private String shippingZone;
    private int transportId;

    public TransportBL(int transportId, LocalDateTime dateTime, TruckBL truck, DriverBL driver,
                       SiteBL source, List<SiteBL> destinations, String shippingZone) {
        this.transportId = transportId;
        this.dateTime = dateTime;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = destinations;
        this.itemIds = new ArrayList<>();
        this.shippingZone = shippingZone;
        validateTransport();
    }

    private void validateTransport() {
        if (!driver.canDriveTruck(truck)) {
            throw new IllegalArgumentException("Driver's license doesn't match truck requirements");
        }
        if (destinations == null || destinations.isEmpty()) {
            throw new IllegalArgumentException("Transport must have at least one destination");
        }
    }

    public void setActualWeight(double weight) {
        if (weight > truck.getMaxWeight()) {
            throw new IllegalArgumentException("Weight exceeds truck's maximum capacity");
        }
        this.actualWeight = weight;
    }

    public void addItem(String itemId) {
        itemIds.add(itemId);
    }

    public boolean validateWeight() {
        return actualWeight <= truck.getMaxWeight();
    }
    public void updateTruck(TruckBL newTruck) {
        if (!driver.canDriveTruck(newTruck)) {
            throw new IllegalArgumentException("Driver's license doesn't match new truck requirements");
        }
        this.truck = newTruck;
    }

    public void updateDestinations(List<SiteBL> newDestinations) {
        if (newDestinations == null || newDestinations.isEmpty()) {
            throw new IllegalArgumentException("Transport must have at least one destination");
        }
        this.destinations = new ArrayList<>(newDestinations);
    }
    // Getters
    public int getTransportId() {
        return transportId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public SiteBL getSource() {
        return source;
    }

    public List<SiteBL> getDestinations() {
        return destinations;
    }

    public TruckBL getTruck() {
        return truck;
    }

    public DriverBL getDriver() {
        return driver;
    }

    public double getActualWeight() {
        return actualWeight;
    }

    public List<String> getItemIds() {
        return itemIds;
    }

    public String getShippingZone() {
        return shippingZone;
    }

    public
}