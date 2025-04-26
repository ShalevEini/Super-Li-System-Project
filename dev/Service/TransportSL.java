package Service;

import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.TransportBL;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransportSL {
    private Date date;
    private String departureTime;
    private TruckSL truck;
    private DriverSL driver;
    private SiteSL source;
    private List<SiteSL> destinations;
    private TransportDocumentSL document;
    private ShippingAreaSL shippingArea;

    public TransportSL(TransportBL transport) {
        this.date = transport.getDateTime();
        this.departureTime = transport.getDepartureTime();
        this.truck = new TruckSL(transport.getTruck());
        this.driver = new DriverSL(transport.getDriver());
        this.source = new SiteSL(transport.getSource());

        this.destinations = new ArrayList<>();
        for (SiteBL site : transport.getDestinations()) {
            this.destinations.add(new SiteSL(site));
        }

        this.document = new TransportDocumentSL(transport.getDocument());
        this.shippingArea = new ShippingAreaSL(transport.getShippingArea());
    }

    public Date getDate() {
        return date;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public TruckSL getTruck() {
        return truck;
    }

    public DriverSL getDriver() {
        return driver;
    }

    public SiteSL getSource() {
        return source;
    }

    public List<SiteSL> getDestinations() {
        return destinations;
    }

    public TransportDocumentSL getDocument() {
        return document;
    }

    public ShippingAreaSL getShippingArea() {
        return shippingArea;
    }
}
