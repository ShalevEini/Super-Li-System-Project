package DataAccessLayer;

import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TransportDAO {
    private int transportId;
    private LocalDateTime dateTime;
    private String truckLicenseNumber;
    private String driverName;
    private String sourceAddress;
    private double overallShipmentWeight;
    private List<TransportDocumentDAO> transportDocuments;

    private boolean isPersisted = false;
    private transient TransportController controller;

    public static final String CN_TRANSPORT_ID = "transportId";
    public static final String CN_DATE_TIME = "dateTime";
    public static final String CN_TRUCK_LICENSE_NUMBER = "truckLicenseNumber";
    public static final String CN_DRIVER_NAME = "driverName";
    public static final String CN_SOURCE_ADDRESS = "sourceAddress";
    public static final String CN_OVERALL_SHIPMENT_WEIGHT = "overallShipmentWeight";



    public TransportDAO(int transportId, LocalDateTime dateTime, String truckLicenseNumber, String driverName, String sourceAddress, double overallShipmentWeight) {
        this.transportId = transportId;
        this.dateTime = dateTime;
        this.truckLicenseNumber = truckLicenseNumber;
        this.driverName = driverName;
        this.sourceAddress = sourceAddress;
        this.overallShipmentWeight = overallShipmentWeight;
        this.controller = new TransportController();
        this.transportDocuments = new ArrayList<>();
    }

    public int getTransportId() { return transportId; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getTruckLicenseNumber() { return truckLicenseNumber; }
    public String getDriverName() { return driverName; }
    public String getSourceAddress() { return sourceAddress; }
    public double getOverallShipmentWeight() { return overallShipmentWeight; }
    public List<TransportDocumentDAO> getTransportDocuments() { return new ArrayList<>(transportDocuments); }

    public void setTransportId(int transportId) { this.transportId = transportId; }

    public void setDateTime(LocalDateTime dateTime) throws Exception {
        this.dateTime = dateTime;
        if(isPersisted) controller.updateTransportDetail(CN_DATE_TIME, this.transportId, dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }
    public void setTruckLicenseNumber(String truckLicenseNumber) throws Exception {
        this.truckLicenseNumber = truckLicenseNumber;
        if(isPersisted) controller.updateTransportDetail(CN_TRUCK_LICENSE_NUMBER, this.transportId, truckLicenseNumber);
    }
    public void setDriverName(String driverName) throws Exception {
        this.driverName = driverName;
        if(isPersisted) controller.updateTransportDetail(CN_DRIVER_NAME, this.transportId, driverName);
    }
    public void setSourceAddress(String sourceAddress) throws Exception {
        this.sourceAddress = sourceAddress;
        if(isPersisted) controller.updateTransportDetail(CN_SOURCE_ADDRESS, this.transportId, sourceAddress);
    }
    public void setOverallShipmentWeight(double overallShipmentWeight) throws Exception {
        this.overallShipmentWeight = overallShipmentWeight;
        if(isPersisted) controller.updateTransportDetail(CN_OVERALL_SHIPMENT_WEIGHT, this.transportId, String.valueOf(overallShipmentWeight));
    }

    public void setTransportDocuments(List<TransportDocumentDAO> transportDocuments) {
        this.transportDocuments = new ArrayList<>(transportDocuments);
    }
    public void addTransportDocumentDAO(TransportDocumentDAO docDAO) {
        if (this.transportDocuments == null) {
            this.transportDocuments = new ArrayList<>();
        }
        this.transportDocuments.add(docDAO);
    }

    public void persist() throws Exception {
        if (isPersisted && transportId > 0) {
            controller.updateTransportDetail(CN_DATE_TIME, this.transportId, this.dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            controller.updateTransportDetail(CN_TRUCK_LICENSE_NUMBER, this.transportId, this.truckLicenseNumber);
            controller.updateTransportDetail(CN_DRIVER_NAME, this.transportId, this.driverName);
            controller.updateTransportDetail(CN_SOURCE_ADDRESS, this.transportId, this.sourceAddress);
            controller.updateTransportDetail(CN_OVERALL_SHIPMENT_WEIGHT, this.transportId, String.valueOf(this.overallShipmentWeight));
        } else {
            controller.addTransport(this);
            this.isPersisted = true;
        }

        TransportDocumentController tdc = new TransportDocumentController();
        tdc.deleteDocumentsByTransportIdCascade(this.transportId);

        for (TransportDocumentDAO docDAO : this.transportDocuments) {
            docDAO.setTransportId(this.transportId);
            docDAO.persist();
        }
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }

    public String getTruck() {
        return truckLicenseNumber;
    }

    public String getDriver() {
        return driverName;
    }

    public SiteDAO getSource() {
        SiteController sc = new SiteController();
        return sc.getSiteByAddress(this.sourceAddress);
    }

//    public TransportBL toDomainObject() {
//        SiteController sc = new SiteController();
//        SiteDAO sourceSiteDAO = sc.getSiteByAddress(this.sourceAddress);
//        if (sourceSiteDAO == null) {
//            System.err.println("Warning: Could not find source site DAO for address: " + this.sourceAddress + " when converting TransportDAO to BL.");
//            return null;
//        }
//        SiteBL sourceBL = sourceSiteDAO.toDomainObject();
//
//        List<TransportDocumentBL> documentBLs = new ArrayList<>();
//        TransportDocumentController tdc = new TransportDocumentController();
//        List<TransportDocumentDAO> docDAOs = tdc.getDocumentsByTransportId(this.transportId);
//
//        for(TransportDocumentDAO docDAO : docDAOs){
//            SiteDAO destSiteDAO = sc.getSiteByAddress(docDAO.getDestinationAddress());
//            if(destSiteDAO == null){
//                System.err.println("Warning: Could not find destination site DAO for address: " + docDAO.getDestinationAddress());
//                continue;
//            }
//            documentBLs.add(docDAO.toDomainObject(destSiteDAO));
//        }
//        return new TransportBL(this.dateTime, this.truckLicenseNumber, this.driverName, sourceBL, documentBLs, this.overallShipmentWeight);
//    }
}