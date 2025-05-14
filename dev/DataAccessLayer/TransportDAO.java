package DataAccessLayer;

import DataAccessLayer.Transport.SiteController;
import DataAccessLayer.Transport.SiteDAO;
import DomainLayer.ShiftBL;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TransportDAO {
    private LocalDateTime dateTime;
    private ShiftBL.shiftType whichShift;
    private String truckLicenseNumber;
    private String driverName;
    private String sourceAddress;
    private double overallShipmentWeight;
    private List<DocumentItemDAO> transportDocuments;


    private boolean isPersisted = false;
    private transient TransportController controller=new TransportController();

    public static final String CN_WHICH_SHIFT = "whichShift";
    public static final String CN_DATE_TIME = "dateTime";
    public static final String CN_TRUCK_LICENSE_NUMBER = "truckLicenseNumber";
    public static final String CN_DRIVER_NAME = "driverName";
    public static final String CN_SOURCE_ADDRESS = "sourceAddress";
    public static final String CN_OVERALL_SHIPMENT_WEIGHT = "overallShipmentWeight";



    public TransportDAO(ShiftBL.shiftType type, LocalDateTime dateTime, String truckLicenseNumber, String driverName, String sourceAddress, double overallShipmentWeight) {
        this.whichShift = type;
        this.dateTime = dateTime;
        this.truckLicenseNumber = truckLicenseNumber;
        this.driverName = driverName;
        this.sourceAddress = sourceAddress;
        this.overallShipmentWeight = overallShipmentWeight;
        this.transportDocuments = new ArrayList<>();
    }
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public ShiftBL.shiftType getWhichShift() {
        return whichShift;
    }

    public void setWhichShift(ShiftBL.shiftType whichShift) {
        this.whichShift = whichShift;
    }

    public String getTruckLicenseNumber() {
        return truckLicenseNumber;
    }

    public void setTruckLicenseNumber(String truckLicenseNumber) {
        if(isPersisted){
            try {
                controller.updateStringField(this, CN_TRUCK_LICENSE_NUMBER, truckLicenseNumber);
                this.truckLicenseNumber = truckLicenseNumber;

            }catch (Exception e){
                throw  new RuntimeException(e.getMessage());
            }
        }
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        if(isPersisted){
            try {
                System.out.println(driverName);
                controller.updateStringField(this,CN_DRIVER_NAME,driverName);
                this.driverName = driverName;

            }catch (Exception e){
                throw  new RuntimeException(e.getMessage());
            }
        }

    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public double getOverallShipmentWeight() {
        return overallShipmentWeight;
    }

    public void setOverallShipmentWeight(double overallShipmentWeight) {
        if(isPersisted){
            this.overallShipmentWeight = overallShipmentWeight;
            try {
                controller.updateShipmentWeight(this,overallShipmentWeight);
            }catch (Exception e){
                throw  new RuntimeException(e.getMessage());
            }
        }
    }

    public List<DocumentItemDAO> getTransportDocuments() {
        return transportDocuments;
    }

    public void setTransportDocuments(List<DocumentItemDAO> transportDocuments) {
        this.transportDocuments = transportDocuments;
    }
    public void Persist(){
        try {
            controller.addTransport(this);

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        isPersisted=true;
    }
    public boolean isPersisted() {
        return isPersisted;
    }

    public void setPersisted(boolean persisted) {
        isPersisted = persisted;
    }

    public TransportController getController() {
        return controller;
    }

    public void setController(TransportController controller) {
        this.controller = controller;
    }
    public void delete(){
        try {
            controller.removeTransport(this);
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }

}