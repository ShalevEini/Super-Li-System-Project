package DomainLayer.ShipmentsBL;

import DomainLayer.*;
import General.LicenseType;

import java.security.KeyStore;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

public class TransportFacade {
    private Map<BranchBL, List<TransportBL>> transportMap=new HashMap<BranchBL,List<TransportBL>>();
    private TruckFacade truckFacade;
    private ItemFacade itemFacade;
    private SiteFacade siteFacade;
    private WorkerFacade workerFacade;
    private  BranchFacade branchFacade;
    public TransportFacade(TruckFacade truckFacade,ItemFacade itemFacade,SiteFacade siteFacade,WorkerFacade workerFacade,BranchFacade branchFacade) {
        this.truckFacade=truckFacade;
        this.itemFacade=itemFacade;
        this.siteFacade=siteFacade;
        this.workerFacade=workerFacade;
        this.branchFacade=branchFacade;
    }
    public TransportBL AddTransport(ShiftBL.shiftType type,String Branch,Date date,String truckLicensePlate,String driverID,Map<String,Map<String,Integer>>destinations,String site ) {
        Worker w=workerFacade.getWorker(driverID);
        BranchBL b=branchFacade.getBranch(Branch);
        List<LicenseType> licenseTypeList=w.getLicenseTypes();
        boolean CanDrive= truckFacade.canDrive(truckLicensePlate,licenseTypeList);
        if(!CanDrive) {
            throw new IllegalArgumentException("Truck license plate you can not drive on: "+truckLicensePlate);
        }
        double weight=getWeight(destinations);
        List<TransportDocumentBL> documentBLS=getTransportDocumentBL(destinations);
        TruckBL truckBL=truckFacade.getTruck(truckLicensePlate);
        if(weight>truckBL.getMaxWeight()){
            throw  new RuntimeException("the weight of the products is greater than max weight");
        }

        LocalDateTime localDateTime = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        SiteBL siteBL=siteFacade.getSite(site);
        List<TransportBL> transportBL1=transportMap.get(b);
        for(TransportBL transportBL:transportBL1) {
            boolean sameDay = localDateTime.toLocalDate().equals(transportBL.getDateTime().toLocalDate());
            if(sameDay&& transportBL.getShiftType().equals(type) && transportBL.getTruck().equals(truckLicensePlate)) {
                throw new RuntimeException("the truck license plate you can not drive on: "+truckLicensePlate);
            }
            if(sameDay&& transportBL.getShiftType().equals(type) && transportBL.getDriverName().equals(driverID)){
                throw new RuntimeException("the driver id you can not drive on: "+driverID);
            }
        }
        TransportBL transportBL=new TransportBL(localDateTime,truckLicensePlate,driverID,siteBL,documentBLS,weight,b,type);
        if(transportMap.get(b)==null){
            transportMap.put(b,new ArrayList<>());
        }
        transportMap.get(b).add(transportBL);
        return transportBL;
    }
    public TransportBL removeTransport(String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,Branch,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        BranchBL b=branchFacade.getBranch(Branch);
        transportMap.get(b).remove(transportBL);
        return transportBL;
    }
    public TransportBL addTransportItem(Integer num,String site,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,Branch,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        ItemBL itemBL=itemFacade.getItem(Product);
        SiteBL siteBL=siteFacade.getSite(site);
        transportBL.addProduct(itemBL,num,siteBL);
        return  transportBL;
    }
    public TransportBL removeTransportItem(Integer num,String site,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,Branch,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        ItemBL itemBL=itemFacade.getItem(Product);
        SiteBL siteBL=siteFacade.getSite(site);
        transportBL.removeItem(itemBL,num,siteBL);
        return  transportBL;
    }

    public double getWeight(Map<String,Map<String,Integer>>destinations ){
        double weight=0;
        for(Map.Entry<String,Map<String,Integer>> entry:destinations.entrySet()) {
            Map<String,Integer> destination=entry.getValue();
            for(Map.Entry<String,Integer> destinationEntry:destination.entrySet()) {
                ItemBL itemBL = itemFacade.getItem(destinationEntry.getKey());
                weight=weight+itemBL.getWeight()*destinationEntry.getValue();
            }
        }
        return weight;
    }
    public List<TransportDocumentBL> getTransportDocumentBL(Map<String,Map<String,Integer>>destinations ){
        List<TransportDocumentBL> TransportDocumentBL=new ArrayList<>();

        for(Map.Entry<String,Map<String,Integer>> entry:destinations.entrySet()) {
            Map<String,Integer> destination=entry.getValue();
            Map<ItemBL,Integer> items=new HashMap<>();
            for(Map.Entry<String,Integer> destinationEntry:destination.entrySet()) {
                ItemBL itemBL = itemFacade.getItem(destinationEntry.getKey());
                items.put(itemBL,destinationEntry.getValue());
            }
            SiteBL siteBL=siteFacade.getSite(entry.getKey());
            TransportDocumentBL transportDocumentBL=new TransportDocumentBL(items,siteBL);
            TransportDocumentBL.add(transportDocumentBL);
        }

        return TransportDocumentBL;
    }
    public TransportBL findTransport(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        BranchBL branch = branchFacade.getBranch(branchName);
        workerFacade.getWorker(workerId);
        for (Map.Entry<BranchBL, List<TransportBL>> entry : transportMap.entrySet()) {
            List<TransportBL> transports = entry.getValue();

            for (TransportBL transport : transports) {
                if (transport.getDriverName().equals(workerId) &&
                        transport.getDateTime().equals(localDateTime) &&
                        transport.getTruck().equals(truckLicensePlate) &&
                        type.equals(transport.getShiftType())) {
                    return transport; // match found
                }
            }
        }
        return null;
    }
    public boolean isDateInPast(LocalDateTime dateTime) {
        return dateTime.isBefore(LocalDateTime.now());
    }
    public  Map<BranchBL,List<TransportBL>> getTransportMap() {
        return transportMap;
    }
    public List<TransportBL> getTransportList(String id) {
        Worker worker = workerFacade.getWorker(id);
        BranchBL branchBL=worker.getBranch();
        List<TransportBL> transportBLList=transportMap.get(branchBL);
        List<TransportBL> transportBLList2=new ArrayList<>();
        for(TransportBL transportBL:transportBLList){
            if(transportBL.getDriverName().equals(id)){
                transportBLList2.add(transportBL);
            }
        }
        return transportBLList2;
    }
    public List<TruckBL> getAvailableTruck(String b,LocalDateTime date,ShiftBL.shiftType type){
        BranchBL branchBL=branchFacade.getBranch(b);
        List<TransportBL> list=transportMap.get(branchBL);
        List<TruckBL> truckBLS=truckFacade.getTruck();
        List<TruckBL> list1=new ArrayList<>();
        for (TruckBL truckBL:truckBLS){
            boolean isFound=false;
            for(TransportBL transportBL:list){
                if(transportBL.getShiftType().equals(type)&&
                transportBL.getDateTime().equals(date)&&
                transportBL.getTruck().equals(truckBL.getLicenseNumber())){
                    isFound=true;
                }
            }
            if(!isFound){
                list1.add(truckBL);
            }
        }
        return  truckBLS;
    }
    public TransportBL changeTruck(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,branchName,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        transportBL.setTruckLicensePlate(truckLicensePlate);
        return  transportBL;
    }
    public TransportBL changeDriver(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,branchName,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        transportBL.setDriverID(workerId);
        return  transportBL;
    }


}
