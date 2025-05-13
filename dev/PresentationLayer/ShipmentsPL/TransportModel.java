package PresentationLayer.ShipmentsPL;

import DomainLayer.ShiftBL;
import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;
import PresentationLayer.WorkersModels.DriverModel;
import Service.TransportService.SiteSL;
import Service.TransportService.TransportDocumentSL;
import Service.TransportService.TransportSL;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransportModel {
    private LocalDateTime dateTime;
    private String truckLicensePlate;
    private String driverName;
    private SiteModel source;
    private List<TransportDocumentModel> destinations;
    private double shipmentWeight;
    private ShiftBL.shiftType shiftType;

    public TransportModel(LocalDateTime dateTime, String truck, String driverName, SiteModel source, List<TransportDocumentModel> destinations) {
        this.dateTime = dateTime;
        this.truckLicensePlate = truck;
        this.driverName = driverName;
        this.source = source;
        this.destinations = new ArrayList<>(destinations);
        this.shipmentWeight = getShipmentWeight();
    }
    public  TransportModel(TransportSL transportSL){
        this.dateTime = transportSL.getDateTime();
        this.truckLicensePlate = transportSL.getTruck();
        this.driverName = transportSL.getDriverName();
        this.source = new SiteModel(transportSL.getSource());
        this.shipmentWeight = transportSL.getShipmentWeight();
        this.shiftType = transportSL.getShiftType();
        this.destinations=new ArrayList<>();
        for(TransportDocumentSL transportDocumentBL:transportSL.getDestinations()){
            this.destinations.add(new TransportDocumentModel(transportDocumentBL));
        }
    }


    public String getTruckLicensePlate() {
        return truckLicensePlate;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getTruck() {
        return truckLicensePlate;
    }

    public String getDriver() {
        return driverName;
    }

    public SiteModel getSource() {
        return source;
    }

    public List<TransportDocumentModel> getDestinations() {
        return List.copyOf(destinations);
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

    public void removeItem(SiteBL Site, String itemName, int quantity) {
        for (TransportDocumentModel destination : destinations) {
            if (destination.getDestination().getAddress().equals(Site.getAddress())) {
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

    public void setTruck(String truck) {
        this.truckLicensePlate = truck;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Transport Details ===\n");
        sb.append("Date & Time: ").append(dateTime).append("\n");
        sb.append("Truck License Plate: ").append(truckLicensePlate).append("\n");
        sb.append("Driver: ").append(driverName).append("\n");
        sb.append("Source Site: ").append(source.getAddress()).append("\n");
        sb.append("Shift Type: ").append(shiftType != null ? shiftType.name() : "N/A").append("\n");
        sb.append("Total Shipment Weight: ").append(getShipmentWeight()).append(" kg\n");
        sb.append("Destinations:\n");

        for (TransportDocumentModel doc : destinations) {
            sb.append(doc.toString()).append("\n");
        }

        return sb.toString();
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
