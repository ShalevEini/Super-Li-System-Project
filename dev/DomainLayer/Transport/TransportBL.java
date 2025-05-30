package DomainLayer.Transport;

import DataAccessLayer.Transport.DocumentItemDAO;
import DataAccessLayer.Transport.TransportDAO;
import DomainLayer.Item.ItemBL;
import DomainLayer.Site.SiteBL;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Shift.ShiftBL;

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
    private TransportDAO dao;
    private List<DocumentItemDAO> documentItemDAOS=new ArrayList<>();


    public TransportBL(LocalDateTime date, String truck, String driver, SiteBL source, List<TransportDocumentBL> destinations, double currentWeight,ShiftBL.shiftType type) {
        dao=new TransportDAO(type,date,truck,driver,source.getAddress(),currentWeight);
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverID = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
        this.shiftType = type;
        for(TransportDocumentBL destination:destinations){
            for(Map.Entry<ItemBL,Integer> entry : destination.getItems().entrySet()){
                DocumentItemDAO documentItemDAO=(new DocumentItemDAO(driver,truck,dateTime,type,entry.getKey().getName()
                        ,entry.getValue(),destination.getDestination().getName()));
                documentItemDAO.persist();
                documentItemDAOS.add(documentItemDAO);

            }
        }
        dao.Persist();
    }
    public TransportBL(TransportDAO transportDAO,SiteBL siteBL,List<TransportDocumentBL> documentBLS,double weight,List<DocumentItemDAO> documentItemDAOS){
        this.dateTime=transportDAO.getDateTime();
        this.truckLicensePlate=transportDAO.getTruckLicenseNumber();
        this.driverID=transportDAO.getDriverName();
        this.source=siteBL;
        this.destinations=documentBLS;
        this.shipmentWeight=weight;
        this.shiftType=transportDAO.getWhichShift();
        this.documentItemDAOS=documentItemDAOS;
        for(DocumentItemDAO documentItemDAO:documentItemDAOS){
            documentItemDAO.AfterPersist();
        }
        this.dao=transportDAO;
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
        dao.setTruckLicenseNumber(licensePlate);
        for (DocumentItemDAO d:documentItemDAOS){
            d.setTruck(licensePlate);
        }
        this.truckLicensePlate=licensePlate;
    }
    public void CanDrive(double weight){
        if(weight<shipmentWeight){
            throw new RuntimeException("the truck can not move this weight");
        }
    }
    public  void setDriverID(String DriverID){
        dao.setDriverName(DriverID);
        for (DocumentItemDAO d:documentItemDAOS){
            d.setDriverName(DriverID);
        }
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
        DocumentItemDAO d1=null;
        for(DocumentItemDAO documentItemDAO:documentItemDAOS){
//            System.out.println(documentItemDAO.getBranch()+","+documentItemDAO.getItem());
            if(documentItemDAO.getBranch().equals(siteBL.getName())&& documentItemDAO.getItem().equals(itemBL.getName())){
                d1=documentItemDAO;
            }
        }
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
            DocumentItemDAO documentItemDAO=new DocumentItemDAO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName(),num,siteBL.getName());
            documentItemDAO.persist();
            documentItemDAOS.add(documentItemDAO);
            destinations.add(transportDocumentBL);
        }else {
            int howMuch=d.getNum(itemBL);
            d.AddProduct(itemBL,num);
            if(d1!=null){
//                System.out.println(d1.getBranch()+","+d1.getItem());
                d1.setQuantity(d.getNum(itemBL));
            }
            else {

                DocumentItemDAO documentItemDAO=new DocumentItemDAO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName(),num,siteBL.getName());
                documentItemDAO.persist();
                documentItemDAOS.add(documentItemDAO);

            }
        }
        this.shipmentWeight=shipmentWeight+itemBL.getWeight()*num;
        dao.setOverallShipmentWeight(shipmentWeight);

    }
    public  void removeItem(ItemBL itemBL,Integer num,BranchBL siteBL,String workerBranch) {
        boolean isFound = false;
        TransportDocumentBL d = null;
        DocumentItemDAO d1=null;
        for (TransportDocumentBL destination : destinations) {
            if(destination.getDestination()==siteBL){
                isFound = true;
                d=destination;

            }
        }
        for(DocumentItemDAO documentItemDAO:documentItemDAOS){
            if(documentItemDAO.getBranch().equals(siteBL.getName())&& documentItemDAO.getItem().equals(itemBL.getName())){
                d1=documentItemDAO;
            }
        }
        if(!isFound){
            throw  new RuntimeException("the site is not found");

        }else {

            d.removeProdcut(itemBL,num);
            if(d.isEmpty()){
                if(workerBranch.equals(siteBL.getName())){
                    d.AddProduct(itemBL,num);
                    throw new RuntimeException("you can not delete this product because if you do it the branch will hsve no order so his worker do not need to get to the transport");

                }else {
                    destinations.remove(d);
                    if(d1!=null){
                        d1.delete();
                        documentItemDAOS.remove(d1);
                    }
                    else{
                        throw new RuntimeException("transport Class remove product fail product not found 1");
                    }
                }
            }else {
                if (d1!=null){

                    d1.setQuantity(d.getNum(itemBL));
                    if(d.getNum(itemBL)==0){
                        d1.delete();
                        documentItemDAOS.remove(d1);
                    }
                }
                else {
                    throw new RuntimeException("transport Class remove product fail product not found 1");

                }
            }

        }
        shipmentWeight=shipmentWeight-itemBL.getWeight()*num;
        dao.setOverallShipmentWeight(shipmentWeight);


    }
    public boolean oneOfTheDestination(String branch){
        for(TransportDocumentBL transportDocumentBL:destinations){
            System.out.println(transportDocumentBL.getDestination().getName());
            if(transportDocumentBL.getDestination().getName().equals(branch)){
                return  true;
            }
        }
        return  false;
    }
    public void delete(){
        dao.delete();
        for(DocumentItemDAO documentItemDAO:documentItemDAOS){
            documentItemDAO.delete();
        }

    }
    public boolean isInTheDestination(String branch){
        for(TransportDocumentBL transportDocumentBL:destinations){
            if(transportDocumentBL.getDestination().getName().equals(branch)){
                return true;
            }
        }
        return  false;
    }


}
