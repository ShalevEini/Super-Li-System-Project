package DomainLayer.Transport;

import DTO.DocumentItemDTO;
import DTO.TransportDTO;
import DomainLayer.Item.ItemBL;
import DomainLayer.Repository;
import DomainLayer.RepositoryImp;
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
    private boolean isPersist =false;
    public TransportBL(LocalDateTime date, String truck, String driver, SiteBL source, List<TransportDocumentBL> destinations, double currentWeight,ShiftBL.shiftType type) {
        this.dateTime = date;
        this.truckLicensePlate = truck;
        this.driverID = driver;
        this.source = source;
        this.destinations = destinations;
        this.shipmentWeight = currentWeight;
        this.shiftType = type;
        TransportDTO dto=new TransportDTO(dateTime,shiftType,truckLicensePlate,driver,source.getAddress(),shipmentWeight);
        try {
            RepositoryImp.getInstance().addTransport(dto);
            for(TransportDocumentBL destination:destinations){
                for(Map.Entry<ItemBL,Integer> entry : destination.getItems().entrySet()){
                    DocumentItemDTO dto1=new DocumentItemDTO(driver,truck,dateTime,shiftType,entry.getKey().getName(),entry.getValue(),destination.getDestination().getName());
                    RepositoryImp.getInstance().addDocumentItem(dto1);

                }
            }
            isPersist=true;
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }

    }
    public TransportBL(TransportDTO transport,SiteBL siteBL,List<TransportDocumentBL> documentBLS,double weight){
        this.dateTime=transport.dateTime();
        this.truckLicensePlate=transport.truckLicenseNumber();
        this.driverID=transport.driverName();
        this.source=siteBL;
        this.destinations=documentBLS;
        this.shipmentWeight=weight;
        this.shiftType=transport.whichShift();
        isPersist=true;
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
        if(isPersist) {


            TransportDTO transportDTO = new TransportDTO(dateTime, shiftType, truckLicensePlate, driverID, source.getAddress(), shipmentWeight);
            try {
                RepositoryImp.getInstance().updateStringField(transportDTO, TransportNames.CN_TRUCK_LICENSE_NUMBER, licensePlate);
                for (TransportDocumentBL d : destinations) {
                    for (Map.Entry<ItemBL, Integer> entry : d.getItems().entrySet()) {
                        DocumentItemDTO dto = new DocumentItemDTO(driverID, truckLicensePlate, dateTime, shiftType, entry.getKey().getName(), entry.getValue(), d.getDestination().getName());
                        RepositoryImp.getInstance().updateDocumentItemField(dto, TransportDocuemtsNames.CN_TRUCK, licensePlate);

                    }
                }
                this.truckLicensePlate = licensePlate;

            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }

    }
    public void CanDrive(double weight){
        if(weight<shipmentWeight){
            throw new RuntimeException("the truck can not move this weight");
        }
    }
    public  void setDriverID(String DriverID){
        if(isPersist) {
            TransportDTO transportDTO = new TransportDTO(dateTime, shiftType, truckLicensePlate, driverID, source.getAddress(), shipmentWeight);
            try {
                RepositoryImp.getInstance().updateStringField(transportDTO, TransportNames.CN_DRIVER_NAME, DriverID);
                for (TransportDocumentBL d : destinations) {
                    for (Map.Entry<ItemBL, Integer> entry : d.getItems().entrySet()) {
                        DocumentItemDTO dto = new DocumentItemDTO(driverID, truckLicensePlate, dateTime, shiftType, entry.getKey().getName(), entry.getValue(), d.getDestination().getName());
                        RepositoryImp.getInstance().updateDocumentItemField(dto, TransportDocuemtsNames.CN_DRIVER, DriverID);

                    }
                }
                this.driverID = DriverID;

            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }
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
            DocumentItemDTO dto1=new DocumentItemDTO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName()
                    ,num,siteBL.getName());
            try {
                RepositoryImp.getInstance().addDocumentItem(dto1);
            }catch (Exception e){
                throw new RuntimeException(e.getMessage());
            }
            destinations.add(transportDocumentBL);
        }else {
            int howMuch=d.getNum(itemBL);
            d.AddProduct(itemBL,num);
                DocumentItemDTO dto=new DocumentItemDTO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName(),num,d.getDestination().getName());
                try {
                    RepositoryImp.getInstance().updateDocumentItemQuantity(dto);
                }catch (Exception e){
                    throw new RuntimeException(e.getMessage());
                }


        }
        this.shipmentWeight=shipmentWeight+itemBL.getWeight()*num;
        TransportDTO transportDTO=new TransportDTO(dateTime,shiftType,truckLicensePlate,driverID,source.getAddress(),shipmentWeight);
        try {
            RepositoryImp.getInstance().updateShipmentWeight(transportDTO,shipmentWeight);

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
    public  void removeItem(ItemBL itemBL,Integer num,BranchBL siteBL,String workerBranch) {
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
            if(d.isEmpty()){
                if(workerBranch.equals(siteBL.getName())){
                    d.AddProduct(itemBL,num);
                    throw new RuntimeException("you can not delete this product because if you do it the branch will hsve no order so his worker do not need to get to the transport");
                }else {
                    destinations.remove(d);
                    DocumentItemDTO dto=new DocumentItemDTO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName(),num,d.getDestination().getName());
                    try {
                        RepositoryImp.getInstance().deleteDocumentItem(dto);

                    }catch (Exception e){
                        throw new RuntimeException(e.getMessage());
                    }
                }
            }else {
                DocumentItemDTO dto=new DocumentItemDTO(driverID,truckLicensePlate,dateTime,shiftType,itemBL.getName(),d.getNum(itemBL),d.getDestination().getName());
                try {
                    RepositoryImp.getInstance().updateDocumentItemQuantity(dto);
                }catch (Exception e){
                    throw new RuntimeException(e.getMessage());
                }
                if(d.getNum(itemBL)==0){
                    try {
                        RepositoryImp.getInstance().deleteDocumentItem(dto);
                    }catch (Exception e){
                        throw new RuntimeException(e.getMessage());
                    }
                }

//                else {
//                    throw new RuntimeException("transport Class remove product fail product not found 1");
//
//                }
            }

        }
        shipmentWeight=shipmentWeight-itemBL.getWeight()*num;
        TransportDTO transportDTO=new TransportDTO(dateTime,shiftType,truckLicensePlate,driverID,source.getAddress(),shipmentWeight);
        try {
            RepositoryImp.getInstance().updateShipmentWeight(transportDTO,shipmentWeight);

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }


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
        TransportDTO transportDTO=new TransportDTO(dateTime,shiftType,truckLicensePlate,driverID,source.getAddress(),shipmentWeight);
        try {
            RepositoryImp.getInstance().removeTransport(transportDTO);
            for(TransportDocumentBL documentItem:destinations){
                for(Map.Entry<ItemBL,Integer> entry:documentItem.getItems().entrySet()){
                    DocumentItemDTO dto=new DocumentItemDTO(driverID,truckLicensePlate,dateTime,shiftType,entry.getKey().getName(),entry.getValue(),documentItem.getDestination().getName());
                    RepositoryImp.getInstance().deleteDocumentItem(dto);
                }
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e.getMessage());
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
