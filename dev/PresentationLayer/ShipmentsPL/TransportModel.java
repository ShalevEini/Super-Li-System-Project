package PresentationLayer.ShipmentsPL;

import PresentationLayer.WorkersModels.DriverModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransportModel {
    private LocalDateTime dateTime;
    private TruckModel truck;
    private DriverModel driver;
    private SiteModel source;
    private List<TransportDocumentModel> destinations;
    private double shipmentWeight;

    public TransportModel(LocalDateTime dateTime, TruckModel truck, DriverModel driver, SiteModel source, List<TransportDocumentModel> destinations) {
        this.dateTime = dateTime;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = new ArrayList<>(destinations);
        this.shipmentWeight = getShipmentWeight();
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public TruckModel getTruck() {
        return truck;
    }

    public DriverModel getDriver() {
        return driver;
    }

    public SiteModel getSource() {
        return source;
    }

    public List<TransportDocumentModel> getDestinations() {
        return destinations;
    }

    public double getShipmentWeight() {
        double weight = 0;
        for (TransportDocumentModel destination : destinations) {
            weight += destination.getItemTotalWeight();
        }
        return weight;
    }

    public void setShipmentWeight(double shipmentWeight) {
        if (shipmentWeight < 0) {
            throw new IllegalArgumentException("Weight has to be ≥0");
        }
        this.shipmentWeight = shipmentWeight;
    }

    public void removeItem(SiteModel Site, String itemName, int quantity) {
        for (TransportDocumentModel destination : destinations) {
            if (destination.getDestination().equals(Site)) {
                double weightDiff = destination.removeItem(itemName, quantity);
                shipmentWeight -= weightDiff;
                return;
            }
        }
        throw new IllegalArgumentException("Destination not in the transport list");
    }

    public void removeDestination(SiteModel site) {
        for (TransportDocumentModel destination : destinations) {
            if (destination.getDestination().equals(site)) {
                destinations.remove(destination);
                return;
            }
        }
        throw new IllegalArgumentException("Destination not in the transport list");
    }

    public void setTruck(TruckModel truck) {
        this.truck = truck;
    }
}

//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Transport:\n")
//                .append("Time: ").append(dateTime).append("\n")
//                .append("Truck: ").append(truck).append("\n")
//                .append("Driver: ").append(driver).append("\n")
//                .append("Source: ").append(source).append("\n")
//                .append("Destinations:\n");
//        for(TransportDocumentModel site : destinations) {
//            sb.append("- ").append(site.getDestination()).append("\n");
//        }
//        sb.append(document.toString());
//        return sb.toString();
//    }
//}
