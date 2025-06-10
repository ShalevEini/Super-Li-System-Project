package PresentationLayer.TransportMoulde;

import DomainLayer.Shift.ShiftBL;
import General.LicenseType;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.WorkerMoudle.BranchSL;
import Service.WorkerMoudle.Result;
import Service.ServiceFactory;
import Service.TransportMoudle.ItemSL;
import Service.TransportMoudle.SiteSL;
import Service.TransportMoudle.TransportSL;
import Service.TransportMoudle.TruckSL;
import Service.WorkerMoudle.WorkerSL;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class BackendControllerTransport {
    private ServiceFactory serviceFactory;
    private static BackendControllerTransport instance;

    private   BackendControllerTransport(ServiceFactory serviceFactory){
        this.serviceFactory=serviceFactory;
    }
    public static synchronized BackendControllerTransport getInstance() {
        if (instance == null) {
            instance = new BackendControllerTransport(ServiceFactory.getInstance());
        }
        return instance;
    }
    public TruckModel addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight ){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().addTruck(licensePlate,model,maxWeight,licensesRequired,truckWeight);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public TruckModel removeTruck(String licensePlate){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().removeTruck(licensePlate);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public TruckModel getTruck(String licensePlate){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().getTruck(licensePlate);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public  SiteModel addSite(String address,String phoneNumber,String contactPerson){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().addSite(address,phoneNumber,contactPerson);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public  SiteModel removeSite(String address){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().removeSite(address);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public  SiteModel getSite(String address){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().getSite(address);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public ItemModel addItem(String name, double weight){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().addItem(name,weight);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }
    public  ItemModel removeItem(String name){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().removeItem(name);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }
    public  ItemModel getItem(String name){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().getItem(name);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }
    public boolean canRemove(String id, Date date, ShiftBL.shiftType type){
        Result<Boolean> isGood=serviceFactory.getTransportService().canRemove(id,date,type);
        if(isGood.getErrorMessage()!=null){
            throw  new RuntimeException(isGood.getErrorMessage());
        }
        return isGood.getData();
    }
    public List<WorkerModel> getAvailableWorker(String branch, LocalDateTime date, ShiftBL.shiftType type, String Truck){
        Result<List<WorkerSL>> result=serviceFactory.getTransportService().getAvailableWorker(branch,date,type,Truck);
        if(result.getErrorMessage()!=null){
            throw  new RuntimeException(result.getErrorMessage());
        }
        List<WorkerModel> workers =new ArrayList<>();
        for (WorkerSL worker : result.getData()) {
            workers.add(new WorkerModel(worker));
        }
        return workers;
    }
    public List<TruckModel> getAvailableTruck(LocalDateTime date,ShiftBL.shiftType type,Map<String, Map<String,Integer>> products){
        Result<List<TruckSL>> result=serviceFactory.getTransportService().getAvailableTruck(date,type,products);
        if(result.getErrorMessage()!=null){
            throw  new RuntimeException(result.getErrorMessage());
        }
        List<TruckModel> trucks =new ArrayList<>();
        for (TruckSL worker : result.getData()) {
            trucks.add(new TruckModel(worker));
        }
        return trucks;
    }
    public List<TruckModel> getAvailableTruckWeight(LocalDateTime date,ShiftBL.shiftType type,double weight){
        Result<List<TruckSL>> result=serviceFactory.getTransportService().getAvailableTruckWeight(date,type,weight);
        if(result.getErrorMessage()!=null){
            throw  new RuntimeException(result.getErrorMessage());
        }
        List<TruckModel> trucks =new ArrayList<>();
        for (TruckSL worker : result.getData()) {
            trucks.add(new TruckModel(worker));
        }
        return trucks;
    }
    public boolean getAvilableWorker(LocalDateTime date,ShiftBL.shiftType type,String workerId,String truck){
        Result<Boolean> isGood=serviceFactory.getTransportService().getAvilableWorker(date, type, workerId, truck);
        if(isGood.getErrorMessage()!=null){
            throw  new RuntimeException(isGood.getErrorMessage());
        }
        return isGood.getData();
    }
    public boolean canUseTheTruck(String truck,LocalDateTime date,ShiftBL.shiftType type,Map<String,Map<String,Integer>> product){
        Result<Boolean> isGood=serviceFactory.getTransportService().canUseTheTruck(truck, date, type, product);
        if(isGood.getErrorMessage()!=null){
            throw  new RuntimeException(isGood.getErrorMessage());
        }
        return isGood.getData();
    }
    public boolean canDrive(String id,String truck){
        Result<Boolean> isGood=serviceFactory.getTransportService().canDrive(id, truck);
        if(isGood.getErrorMessage()!=null){
            throw  new RuntimeException(isGood.getErrorMessage());
        }
        return isGood.getData();
    }

    public TransportModel addTransport(ShiftBL.shiftType type, LocalDateTime date
            , String truckLicensePlate, String driverID, Map<String, Map<String,Integer>>destinations, String site){
        Result<TransportSL> result=serviceFactory.getTransportService().addTransport(type, date,
                truckLicensePlate, driverID, destinations, site);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new TransportModel(result.getData());

    }
    public TransportModel removeTransport(String workerId, LocalDateTime localDateTime,
                                          String truckLicensePlate, ShiftBL.shiftType type){
        Result<TransportSL> result=serviceFactory.getTransportService().removeTransport(workerId,localDateTime,truckLicensePlate
        ,type);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new TransportModel(result.getData());
    }
    public List<TransportModel> getTransportMap(){
        Result<List<TransportSL>> listResult=serviceFactory.getTransportService().getTransportMap();
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        List<TransportModel> transportModelList=new ArrayList<>();
        for (TransportSL transportSL:listResult.getData()){
            transportModelList.add(new TransportModel(transportSL));
        }
        return transportModelList;
    }
    public List<TransportModel> getTransportForWorkers(String id){

        Result<List<TransportSL>> listResult=serviceFactory.getTransportService().getTransportList(id);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        List<TransportModel> transportModelList=new ArrayList<>();
        for (TransportSL transportSL:listResult.getData()){
            transportModelList.add(new TransportModel(transportSL));
        }

        return transportModelList;
    }
    public TransportModel findTransport(String workerId, LocalDateTime localDateTime,
                                              String truckLicensePlate, ShiftBL.shiftType type){
        Result<TransportSL> listResult=serviceFactory.getTransportService().findTransport(workerId, localDateTime, truckLicensePlate, type);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }

        return new TransportModel(listResult.getData());
    }
    public TransportModel findTransportById(String workerId, LocalDateTime localDateTime,
                                         ShiftBL.shiftType type){
        Result<TransportSL> listResult=serviceFactory.getTransportService().findTransportById(workerId, localDateTime,type);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }

        return new TransportModel(listResult.getData());
    }
    public TransportModel addTransportItem(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        Result<TransportSL> listResult=serviceFactory.getTransportService().addTransportItem(num, Product, workerId, Branch
                , localDateTime, truckLicensePlate, type);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        return new TransportModel(listResult.getData());
    }
    public  TransportModel removeTransportItem(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        Result<TransportSL> listResult=serviceFactory.getTransportService().removeTransportItem(num, Product, workerId, Branch
                , localDateTime, truckLicensePlate, type);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        return new TransportModel(listResult.getData());
    }
    public TransportModel changeDriver(String workerId, LocalDateTime localDateTime
            , String truckLicensePlate, ShiftBL.shiftType type,String newDriver){
        Result<TransportSL> listResult=serviceFactory.getTransportService().changeDriver(workerId,localDateTime
                ,truckLicensePlate,type,newDriver);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        return new TransportModel(listResult.getData());
    }
    public TransportModel changeTruck(String workerId, LocalDateTime localDateTime
            , String truckLicensePlate, ShiftBL.shiftType type,String newTruck){
        Result<TransportSL> listResult=serviceFactory.getTransportService().changeTruck(workerId,localDateTime
                ,truckLicensePlate,type,newTruck);
        if(listResult.getErrorMessage()!=null){
            throw new RuntimeException(listResult.getErrorMessage());
        }
        return new TransportModel(listResult.getData());
    }
    public List<BranchModel> LegalBranches(Date date,ShiftBL.shiftType type){
        Result<List<BranchSL>> result=serviceFactory.getTransportService().LegalBranches(date,type);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<BranchModel> list=new ArrayList<>();
        for(BranchSL b:result.getData()){
            list.add(new BranchModel(b));
        }
        return list;
    }
    public List<SiteModel> LegalSite(Date date,ShiftBL.shiftType type){
        Result<List<SiteSL>> result=serviceFactory.getTransportService().LegalSites(date,type);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<SiteModel> list=new ArrayList<>();
        for(SiteSL b:result.getData()){
            list.add(new SiteModel(b));
        }
        return list;
    }
    public List<SiteModel> getAllSites(){
        Result<List<SiteSL>> result=serviceFactory.getSiteService().getSites();
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<SiteModel> list=new ArrayList<>();
        for(SiteSL b:result.getData()){
            list.add(new SiteModel(b));
        }
        return list;
    }
    public List<ItemModel> getAllItems(){
        Result<List<ItemSL>> result=serviceFactory.getItemService().getAllItems();
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<ItemModel> list=new ArrayList<>();
        for(ItemSL b:result.getData()){
            list.add(new ItemModel(b));
        }
        return list;
    }
    public List<TruckModel> getAllTruck(){
        Result<List<TruckSL> >result=serviceFactory.getTruckService().getAllTrucks();
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<TruckModel> list=new ArrayList<>();
        for(TruckSL b:result.getData()){
            list.add(new TruckModel(b));
        }
        return list;
    }





}
