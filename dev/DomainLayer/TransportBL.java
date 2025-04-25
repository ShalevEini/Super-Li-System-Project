package DomainLayer;

import DomainLayer.WorkersBL.DriverBL;

import java.util.Date;
import java.util.List;

public class TransportBL {
    private Date date;
    private String departureTime;
    private TruckBL truck;
    private DriverBL driver;
    private SiteBL source;
    private List<SiteBL> destinations;
    private TransportDocumentBL document;
    private ShippingAreaBL shippingArea;

    public TransportBL(Date date, String departureTime, TruckBL truck, DriverBL driver, SiteBL source,
                       List<SiteBL> destinations, TransportDocumentBL document, ShippingAreaBL shippingArea) {
        this.date = date;
        this.departureTime = departureTime;
        this.truck = truck;
        this.driver = driver;
        this.source = source;
        this.destinations = destinations;
        this.document = document;
        this.shippingArea = shippingArea;
    }

    public Date getDate() {
        return date;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public TruckBL getTruck() {
        return truck;
    }

    public DriverBL getDriver() {
        return driver;
    }

    public SiteBL getSource() {
        return source;
    }

    public List<SiteBL> getDestinations() {
        return destinations;
    }

    public TransportDocumentBL getDocument() {
        return document;
    }

    public ShippingAreaBL getShippingArea() {
        return shippingArea;
    }

    public void setShippingArea(ShippingAreaBL shippingArea) {
        this.shippingArea = shippingArea;
    }
}
