package PresentationLayer;

import PresentationLayer.WorkersModel.DriverModel;
import Service.TransportSL;
import Service.SiteSL;

import java.util.ArrayList;
import java.util.List;

public class TransportModel {
    private String departureTime;
    private TruckModel truck;
    private DriverModel driver;
    private SiteModel source;
    private List<SiteModel> destinations;
    private TransportDocumentModel document;
    private ShippingAreaModel shippingArea;

    public TransportModel(TransportSL transport) {
        this.departureTime = transport.getDepartureTime();
        this.truck = new TruckModel(transport.getTruck());
        this.driver = new DriverModel(transport.getDriver());
        this.source = new SiteModel(transport.getSource());

        this.destinations = new ArrayList<>();
        for (SiteSL site : transport.getDestinations()) {
            this.destinations.add(new SiteModel(site));
        }

        this.document = new TransportDocumentModel(transport.getDocument());
        this.shippingArea = new ShippingAreaModel(transport.getShippingArea());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transport:\n")
                .append("Time: ").append(departureTime).append("\n")
                .append("Truck: ").append(truck).append("\n")
                .append("Driver: ").append(driver).append("\n")
                .append("Source: ").append(source).append("\n")
                .append("Shipping Area: ").append(shippingArea).append("\n")
                .append("Destinations:\n");
        for (SiteModel site : destinations) {
            sb.append("- ").append(site).append("\n");
        }
        sb.append(document.toString());
        return sb.toString();
    }
}
