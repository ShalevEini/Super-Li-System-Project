package DomainLayer.ShipmentsBL;

import DataAccessLayer.TransportDAO;
import DomainLayer.BranchBL;
import DomainLayer.ShiftBL;
import DomainLayer.WorkersBL.DriverBL;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransportBL {
    private LocalDateTime dateTime;
    private String truckLicensePlate;
    private String driverID;
    private SiteBL source;
    private List<TransportDocumentBL> destinations;
    private double shipmentWeight;
    private ShiftBL.shiftType shiftType;


    public TransportBL(LocalDateTime date, String truck, String driver, SiteBL source, List<TransportDocumentBL> destinations, double currentWeight,ShiftBL.shiftType type) {
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverID = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
        this.shiftType = type;
    }
    /*
    public TransportBL(TransportDAO transportDAO) {
        this.dateTime = transportDAO.getDateTime();
        this.truckLicensePlate = transportDAO.getTruck();
        this.driverID = transportDAO.getDriver();
        this.source = new SiteBL(transportDAO.getSource());
        this.destinations = new ArrayList<>();
        for (TransportDocumentBL destination : transportDAO.getDestinations()) {
            destinations.add(new TransportDocumentBL(destination));
        }
        this.shipmentWeight = transportDAO.getShipmentWeight();
    }
    */

//    public TransportBL(TransportModel transport) {
//        this.dateTime = transport.getDateTime();
//        this.truckLicensePlate = transport.getTruck();
//        this.driverID = transport.getDriver();
//        this.source = new SiteBL(transport.getSource());
//        this.destinations = new ArrayList<>();
//        for (TransportDocumentModel destination : transport.getDestinations()) {
//            destinations.add(new TransportDocumentBL(destination));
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
    public void CanDrive(double weight){
        if(weight<shipmentWeight){
            throw new RuntimeException("the truck can not move this weight");
        }
    }
    public  void setDriverID(String DriverID){
        this.driverID=DriverID;
    }

    public String getDriverName() {
        return driverID;
    }

    public SiteBL getSource() {
        return source;
    }

    public List<TransportDocumentBL> getDestinations() {
        return destinations;
    }

    public void addDestination(TransportDocumentBL destination) {
        this.destinations.add(destination);
    }

    public double getTransportWeight() {
        double weight = 0;
        for (TransportDocumentBL destination : destinations) {
            weight += destination.getItemTotalWeight();
        }
        return weight;
    }
    public ShiftBL.shiftType getShiftType() {
        return shiftType;
    }
    public void addProduct(ItemBL itemBL,Integer num,BranchBL siteBL) {
        boolean isFound = false;
        TransportDocumentBL d = null;
        for (TransportDocumentBL destination : destinations) {
            if(destination.getDestination()==siteBL){
                isFound = true;
                d=destination;
            }
        }
        if(!isFound){
            Map<ItemBL, Integer> map = new HashMap<>();
            map.put(itemBL,num);
            TransportDocumentBL transportDocumentBL=new TransportDocumentBL(map,siteBL);
            destinations.add(transportDocumentBL);
        }else {
            d.AddProduct(itemBL,num);
        }
        shipmentWeight=shipmentWeight+itemBL.getWeight()*num;
    }
    public  void removeItem(ItemBL itemBL,Integer num,BranchBL siteBL) {
        boolean isFound = false;
        TransportDocumentBL d = null;
        for (TransportDocumentBL destination : destinations) {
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
        shipmentWeight=shipmentWeight-itemBL.getWeight()*num;

    }
    public boolean oneOfTheDestination(String branch){
        for(TransportDocumentBL transportDocumentBL:destinations){
            if(transportDocumentBL.getDestination().getName().equals(branch)){
                return  true;
            }
        }
        return  false;
    }

}
