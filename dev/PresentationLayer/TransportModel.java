package PresentationLayer;

import java.util.Date;
import java.util.List;

public class TransportModel {
    private Date date;
    private TruckModel truck;
    private DriverModel driver;
    private SiteModel source;
    private List<SiteModel> destinations;
    private double actualWeight;
    private List<String> itemIds;

    public TransportModel(Date date, TruckModel truck, DriverModel driver,
                         SiteModel source, List<SiteModel> destinations,
                         double actualWeight, List<String> itemIds) {
        this.date = date;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = destinations;
        this.actualWeight = actualWeight;
        this.itemIds = itemIds;
        validateWeight();
    }

    private void validateWeight() {
        if (actualWeight > truck.getMaxWeight()) {
            throw new IllegalArgumentException("Actual weight exceeds truck's maximum weight!");
        }
    }

    public String toString() {
        return "Transport [Date: " + date + ", Truck: " + truck +
                ", Driver: " + driver + ", Source: " + source +
                ", Destinations: " + destinations +
                ", Actual Weight: " + actualWeight + ", Items: " + itemIds + "]";
    }
}