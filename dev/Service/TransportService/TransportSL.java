package Service.TransportService;

import DomainLayer.BranchBL;
import DomainLayer.ShiftBL;
import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;
import DomainLayer.WorkersBL.DriverBL;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import Service.BranchSL;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransportSL {
    private LocalDateTime dateTime;
    private String truckLicensePlate;
    private String driverID;
    private SiteSL source;
    private List<TransportDocumentSL> destinations;
    private double shipmentWeight;
    private BranchSL branchSL;

    private ShiftBL.shiftType shiftType;



    public TransportSL(LocalDateTime date, String truck, String driver, SiteSL source, List<TransportDocumentSL> destinations, double currentWeight) {
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverID = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
    }
    public TransportSL(LocalDateTime date, String truck, String driver, SiteSL source, List<TransportDocumentSL> destinations, double currentWeight,BranchSL branchSL,ShiftBL.shiftType type) {
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverID = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
        this.branchSL = branchSL;
        this.shiftType = type;
    }
    public TransportSL(TransportBL transportBL){
        this.dateTime = transportBL.getDateTime();
        this.truckLicensePlate = transportBL.getTruck();
        this.driverID = transportBL.getDriverName();
        this.source = new SiteSL(transportBL.getSource());
        this.shipmentWeight = transportBL.getShipmentWeight();
        this.branchSL = new BranchSL(transportBL.getBranchBL());
        this.shiftType = transportBL.getShiftType();
        this.destinations=new ArrayList<>();
        for(TransportDocumentBL transportDocumentBL:transportBL.getDestinations()){
            this.destinations.add(new TransportDocumentSL(transportDocumentBL));
        }
    }

//    public TransportSL(TransportModel transport) {
//        this.dateTime = transport.getDateTime();
//        this.truckLicensePlate = transport.getTruck();
//        this.driverID = transport.getDriver();
//        this.source = new SiteSL(transport.getSource());
//        this.destinations = new ArrayList<>();
//        for (TransportDocumentModel destination : transport.getDestinations()) {
//            destinations.add(new TransportDocumentSL(destination));
//        }
//        this.shipmentWeight = transport.getShipmentWeight();
//    }

    public double getShipmentWeight() {
        return shipmentWeight;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getTruck() {
        return truckLicensePlate;
    }
    public  void setTruckLicensePlate(String licensePlate){
        this.truckLicensePlate=licensePlate;
    }
    public  void setDriverID(String DriverID){
        this.driverID=DriverID;
    }

    public String getDriverName() {
        return driverID;
    }

    public SiteSL getSource() {
        return source;
    }

    public List<TransportDocumentSL> getDestinations() {
        return destinations;
    }

    public void addDestination(TransportDocumentSL destination) {
        this.destinations.add(destination);
    }

    public double getTransportWeight() {
        double weight = 0;
        for (TransportDocumentSL destination : destinations) {
            weight += destination.getItemTotalWeight();
        }
        return weight;
    }
    public ShiftBL.shiftType getShiftType() {
        return shiftType;
    }
    public void addProduct(ItemSL itemBL,Integer num,SiteSL siteBL) {
        boolean isFound = false;
        TransportDocumentSL d = null;
        for (TransportDocumentSL destination : destinations) {
            if(destination.getDestination()==siteBL){
                isFound = true;
                d=destination;
            }
        }
        if(!isFound){
            Map<ItemSL, Integer> map = new HashMap<>();
            map.put(itemBL,num);
            TransportDocumentSL transportDocumentBL=new TransportDocumentSL(map,siteBL);
        }else {
            d.AddProduct(itemBL,num);
        }
    }
    public  void removeItem(ItemSL itemBL,Integer num,SiteSL siteBL) {
        boolean isFound = false;
        TransportDocumentSL d = null;
        for (TransportDocumentSL destination : destinations) {
            if(destination.getDestination()==siteBL){
                isFound = true;
                d=destination;
            }
        }
        if(!isFound){
            throw  new RuntimeException("the site is not found");

        }else {
            d.removeProdcut(itemBL,num);
        }
    }
}
