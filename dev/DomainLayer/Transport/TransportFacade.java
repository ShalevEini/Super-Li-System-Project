package DomainLayer.Transport;

import DTO.DocumentItemDTO;
import DTO.TransportDTO;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Branch.BranchFacade;
import DomainLayer.Item.ItemBL;
import DomainLayer.Item.ItemFacade;
import DomainLayer.Repository;
import DomainLayer.RepositoryImp;
import DomainLayer.Shift.ShiftBL;
import DomainLayer.Shift.ShiftFacade;
import DomainLayer.Site.SiteBL;
import DomainLayer.Site.SiteFacade;
import DomainLayer.Truck.TruckBL;
import DomainLayer.Truck.TruckFacade;
import DomainLayer.Worker.Worker;
import DomainLayer.Worker.WorkerFacade;
import General.LicenseType;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

public class TransportFacade {
    private  List<TransportBL> transportMap=new ArrayList<>();
    private TruckFacade truckFacade;
    private ItemFacade itemFacade;
    private SiteFacade siteFacade;
    private WorkerFacade workerFacade;
    private BranchFacade branchFacade;
    private ShiftFacade shiftFacade;
    public TransportFacade(ShiftFacade shiftFacade,TruckFacade truckFacade,ItemFacade itemFacade,SiteFacade siteFacade,WorkerFacade workerFacade,BranchFacade branchFacade) {
        this.truckFacade=truckFacade;
        this.itemFacade=itemFacade;
        this.siteFacade=siteFacade;
        this.workerFacade=workerFacade;
        this.branchFacade=branchFacade;
        this.shiftFacade=shiftFacade;
//        LoadData();
    }

    public boolean getAvilableWorker(LocalDateTime date, ShiftBL.shiftType type, String workerId, String truck){
        for(TransportBL transportBL:transportMap){
            if(isSameDate(date,transportBL.getDateTime())&& transportBL.getShiftType().equals(type)&&
                    transportBL.getDriverName().equals(workerId)){
                return false;
            }
        }
        Worker w =workerFacade.getWorker(workerId);
        Date date1 = Date.from(date.atZone(ZoneId.systemDefault()).toInstant());

        boolean isDriver=w.isDriver();
        boolean canDrive=truckFacade.canDrive(truck,w.getLicenseTypes());
        boolean containShift=shiftFacade.inTheShiftAsDriver(workerId,w.getBranch(),date1,type);
        return isDriver&& canDrive&& containShift;

    }
    public boolean getAvilableTruck(LocalDateTime date,ShiftBL.shiftType type,String truck){
        for(TransportBL transportBL:transportMap){
            if(isSameDate(date,transportBL.getDateTime())&& transportBL.getShiftType().equals(type)&&
                    transportBL.getTruck().equals(truck)){
                return false;
            }
        }
        return  true;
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
            BranchBL branchBL=branchFacade.getBranch(entry.getKey());

            TransportDocumentBL transportDocumentBL=new TransportDocumentBL(items,branchBL );
            TransportDocumentBL.add(transportDocumentBL);
        }

        return TransportDocumentBL;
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
    public TransportBL AddTransport(String workerId,String truck,ShiftBL.shiftType type,LocalDateTime dateTime
            ,Map<String,Map<String,Integer>> product,String site){
        Worker w=workerFacade.getWorker(workerId);
        boolean isFree=getAvilableWorker(dateTime,type,workerId,truck);
        if(!isFree){
            throw new RuntimeException("he can not drive this truck or he has no shift in this time or he is not driver");
        }
        TruckBL truckBL= truckFacade.getTruck(truck);
        boolean isFreeTruck=getAvilableTruck(dateTime,type,truck);
        if(!isFreeTruck){
            throw new RuntimeException("the truck already has transport in this time");
        }
        SiteBL siteBL=siteFacade.getSite(site);
        String branchOr= branchFacade.getBranchByAddress(site);
        if(branchOr!=null){
            Date date = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
            boolean isStoreKeeper= shiftFacade.isThereIsStoreKeeper(branchOr,date,type);
            if(!isStoreKeeper){
                throw  new RuntimeException("there is no storekeeper in the source");
            }
        }
        List<TransportDocumentBL> documentBLS=getTransportDocumentBL(product);
        double weight=getWeight(product);
        if(weight+truckBL.getTruckWeight()>truckBL.getMaxWeight()){
            throw new RuntimeException("the weight is too big and the truck can not hold it");
        }
        for (Map.Entry<String,Map<String,Integer>> entry: product.entrySet()){
            Date date = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
            String branch= entry.getKey();
            boolean ContainStorekeeper= shiftFacade.isThereIsStoreKeeper(branch,date,type);
            if(!ContainStorekeeper){
                throw new RuntimeException("the branch : "+branch+" doesn't contain storekeeper");
            }
        }

        boolean one=oneOfTheDestination(w.getBranch().getName(),documentBLS);
        if(  branchOr==null ){
            if(!one){
                throw new RuntimeException("the driver is not one of the destination");
            }
        }else{
            if(!branchOr.equals(w.getBranch().getName())){
                if(!one){
                    throw new RuntimeException("the driver is not one of the destination or the site");
                }
            }
        }

        TransportBL transportBL=new TransportBL(dateTime,truck,workerId,siteBL,documentBLS,weight,type);
        transportMap.add(transportBL);
        return  transportBL;
    }
    public boolean oneOfTheDestination(String branch,List<TransportDocumentBL>destinations){
        for(TransportDocumentBL transportDocumentBL:destinations){
//            System.out.println(transportDocumentBL.getDestination().getName());
            if(transportDocumentBL.getDestination().getName().equals(branch)){
                return  true;
            }
        }
        return  false;
    }

    /////// now we find transport
    public TransportBL findTransport(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        workerFacade.getWorker(workerId);
        for(TransportBL transportBL:transportMap){

            if(transportBL.getTruck().equals(truckLicensePlate)&&
            transportBL.getDriverName().equals(workerId)&&
           isSameDate(localDateTime,transportBL.getDateTime())&&
            transportBL.getShiftType().equals(type)){
                return  transportBL;
            }
        }
        return null;
    }

    public TransportBL removeTransport(String workerId,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to delete is not exist");
        }
        transportBL.delete();
        transportMap.remove(transportBL);
        return transportBL;
    }


    public TransportBL addTransportItem(String Branch,Integer num,String Product,String workerId,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to add item to is not exist");
        }
        ItemBL itemBL=itemFacade.getItem(Product);
        BranchBL branchBL=branchFacade.getBranch(Branch);
        TruckBL truckBL=truckFacade.getTruck(truckLicensePlate);
        if(itemBL.getWeight()*num+transportBL.getTransportWeight()+truckBL.getTruckWeight()>truckBL.getMaxWeight()){
            throw new RuntimeException("the weight of the transport is too big is too big");
        }
        Date date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());

        boolean isStorekeeper= shiftFacade.isThereIsStoreKeeper(Branch,date,type);
        if(!isStorekeeper){
            throw new RuntimeException("there is no storekeeper or shift");
        }
        transportBL.addProduct(itemBL,num,branchBL);
        return  transportBL;
    }
    public TransportBL removeTransportItem(Integer num,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to remove item from is not exist");
        }
        ItemBL itemBL=itemFacade.getItem(Product);
        if(itemBL==null){
            throw new RuntimeException("the item do not exist in the transport");
        }
        BranchBL branchBL=branchFacade.getBranch(Branch);
        Worker w=workerFacade.getWorker(workerId);

        transportBL.removeItem(itemBL,num,branchBL,w.getBranch().getName());
        return  transportBL;
    }




    public boolean isDateInPast(LocalDateTime dateTime) {
        return dateTime.isBefore(LocalDateTime.now());
    }
    public  List<TransportBL> getTransportMap() {
        return transportMap;
    }
    public List<TransportBL> getTransportList(String id) {
        Worker worker = workerFacade.getWorker(id);
        BranchBL branchBL=worker.getBranch();
//        System.out.println(","+id);

        List<TransportBL> transportBLList2=new ArrayList<>();
        for(TransportBL transportBL:transportMap){
//            System.out.println(transportBL.getDriverName()+","+id);

            if(transportBL.getDriverName().equals(id)){
                transportBLList2.add(transportBL);
            }
        }
        return transportBLList2;
    }
    public List<TruckBL> getAvailableTruck(LocalDateTime date,ShiftBL.shiftType type,Map<String,Map<String,Integer>> products){
        List<TruckBL> truckBLS=new ArrayList<>();
        List<TruckBL> truckBLS1=truckFacade.getTruck();
        double weight=getWeight(products);
        for(TruckBL truckBL:truckBLS1){
            boolean isGood=getAvilableTruck(date,type,truckBL.getLicenseNumber());
            if(isGood){
                if(truckBL.getMaxWeight()>=weight+truckBL.getTruckWeight()){
                    truckBLS.add(truckBL);
                }
            }
        }
        return truckBLS;
    }
    public List<TruckBL> getAvailableTruckWeight(LocalDateTime date,ShiftBL.shiftType type,double weight){
        List<TruckBL> truckBLS=new ArrayList<>();
        List<TruckBL> truckBLS1=truckFacade.getTruck();
        for(TruckBL truckBL:truckBLS1){
            boolean isGood=getAvilableTruck(date,type,truckBL.getLicenseNumber());
            if(isGood){
                if(truckBL.getMaxWeight()>=weight+truckBL.getTruckWeight()){
                    truckBLS.add(truckBL);
                }
            }
        }
        return truckBLS;
    }
    public List<Worker> getAvailableWorker(String branch,LocalDateTime date,ShiftBL.shiftType type,String Truck){
        List<Worker> workers=new ArrayList<>();
        List<Worker> workerList=workerFacade.getAllWorkersInTheBranch(branch);
        for(Worker w:workerList){
            if(w.getId().equals("10")){
                int i=0;
            }
            boolean isGood=getAvilableWorker(date,type,w.getId(),Truck);
            if(isGood){
                workers.add(w);
            }
        }
        return  workers;

    }


    public TransportBL changeTruck(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type,String newtruckLicensePlate){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to changeTruck is not exist");
        }
        TruckBL truckBL=truckFacade.getTruck(newtruckLicensePlate);
        boolean isFree =getAvilableTruck(localDateTime,type,newtruckLicensePlate);
        if(!isFree){
            throw  new RuntimeException("the truck already has transport in this time 2");
        }
        Worker worker=workerFacade.getWorker(workerId);
        List<LicenseType> list=worker.getLicenseTypes();
        boolean canDrive =truckFacade.canDrive(newtruckLicensePlate,list);
        if(!canDrive){
            throw new RuntimeException("you can not drive this truck");
        }
        double weight=transportBL.getTransportWeight();
        if(weight+truckBL.getTruckWeight()>truckBL.getMaxWeight()){
            throw new RuntimeException("the weight is too big and the truck can not hold it");
        }
        transportBL.setTruckLicensePlate(newtruckLicensePlate);
        return  transportBL;
    }
    public TransportBL changeDriver(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type,String newDriver){
        if(isDateInPast(localDateTime)){
            throw  new RuntimeException("the date of the transport is pass you can not delete this transport");
        }
        TransportBL transportBL=findTransport(workerId,localDateTime,truckLicensePlate,type);
        if(transportBL==null){
            throw new IllegalArgumentException("the transport you are trying to change Driver is not exist");
        }
        boolean isFree =getAvilableWorker(localDateTime,type,newDriver,truckLicensePlate);
        if(!isFree){
            throw  new RuntimeException("the truck already has transport in this time 3");
        }
        Worker w=workerFacade.getWorker(newDriver);
        boolean one=transportBL.oneOfTheDestination(w.getBranch().getName());
//        System.out.println(one+",one");
        if(!one){
            throw new RuntimeException("the driver do not belong to any of the branches so he doesn't have shift");
        }
        transportBL.setDriverID(newDriver);
        return  transportBL;
    }
    public  boolean canRemove(String DriverId,ShiftBL.shiftType type,LocalDateTime dateTime){
        Date date = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());

        for(TransportBL transportBL:transportMap){
            if(isSameDate(dateTime,transportBL.getDateTime())&&
            transportBL.getDriverName().equals(DriverId)&&
            transportBL.getShiftType().equals(type)){
                return  false;
            }
            if(isSameDate(dateTime,transportBL.getDateTime())&&
                    transportBL.getShiftType().equals(type)){
                Worker worker =workerFacade.getWorker(DriverId);
                int How=shiftFacade.CountStoreKeeper(worker.getBranch().getName(),date,type);

                if(How==1&& shiftFacade.isStorekeeperWithid(DriverId,worker.getBranch().getName(),date,type)){
                    return false;
                }
            }

        }
        return true;
    }
    public boolean canUseTheTruck(String truck,LocalDateTime date,ShiftBL.shiftType type,Map<String,Map<String,Integer>> product){
        boolean isFree=getAvilableTruck(date,type,truck);
        double weight=getWeight(product);
        TruckBL truckBL=truckFacade.getTruck(truck);
        boolean canhold=(weight+truckBL.getTruckWeight())<=truckBL.getMaxWeight();
        return isFree&& canhold;
    }
    public void LoadData(){
        try {
            List<TransportDTO> transportList= RepositoryImp.getInstance().getAllTransports();
            for(TransportDTO transport:transportList){
                List<DocumentItemDTO> documentItemDAOS=RepositoryImp.getInstance().getDocumentsByTransport(transport.dateTime(),
                        transport.whichShift(),transport.driverName(),transport.truckLicenseNumber());

                Map<String,Map<String,Integer>> getDoc=getDoc(documentItemDAOS);
                List<TransportDocumentBL> documentBLS=getTransportDocumentBL(getDoc);
                double weight= getWeight(getDoc);
//                System.out.println(weight);
                SiteBL siteBL=siteFacade.getSite(transport.sourceAddress());
                TransportBL transportBL=new TransportBL(transport,siteBL,documentBLS,weight);
                transportMap.add(transportBL);
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public  Map<String,Map<String,Integer>> getDoc(List<DocumentItemDTO> documentItem){
        Map<String,Map<String,Integer>> list=new HashMap<>();
        for(DocumentItemDTO documentItem1:documentItem){
            list.computeIfAbsent(documentItem1.branch(), k -> new HashMap<>());
            list.get(documentItem1.branch()).put(documentItem1.item(),documentItem1.quantity());
        }
        return list;
    }
    public boolean isTheDestination(String branch,TransportBL transportBL){
        return transportBL.isInTheDestination(branch);
    }
    public List<SiteBL> LegalSites(Date date,ShiftBL.shiftType type){
        List<SiteBL> siteBLS=new ArrayList<>();
        List<SiteBL> siteBLS1=siteFacade.getSite();
        for(SiteBL siteBL:siteBLS1){
            String b= branchFacade.getBranchByAddress(siteBL.getAddress());
            if(b==null){
                siteBLS.add(siteBL);
            }
            else{
                try {
                    boolean istrue= shiftFacade.isThereIsStoreKeeper(b,date,type);
                    if(istrue){
                        siteBLS.add(siteBL);
                    }
                }catch (Exception e){

                }

            }
        }
        return  siteBLS;
    }
    public List<BranchBL> LegalBranches(Date date,ShiftBL.shiftType type){
        List<BranchBL> branches=new ArrayList<>();
        List<BranchBL> branchBLS=branchFacade.getBranch();
        for(BranchBL branchBL:branchBLS){
            try {
                boolean isTrue=shiftFacade.isThereIsStoreKeeper(branchBL.getName(),date,type);
                if(isTrue){
                    branches.add(branchBL);
                }
            }
            catch (Exception e){

            }

        }
        return  branches;
    }
    public void CreateTransport(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 18, 12, 0);
        SiteBL siteBL=siteFacade.getSite("1");
        if(siteBL==null){
            throw new RuntimeException("rdgrdgdsrgsg");
        }
        Map<String,Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);
        TransportBL transportBL=new TransportBL(dateTime,"1","8",siteBL,
                getTransportDocumentBL(products),getWeight(products),ShiftBL.shiftType.Night );
        transportMap.add(transportBL);
    }
    public void CreateTransport1(){
        LocalDateTime dateTime = LocalDateTime.of(2026, 5, 19, 12, 0);
        SiteBL siteBL=siteFacade.getSite("1");
        if(siteBL==null){
            throw new RuntimeException("rdgrdgdsrgsg");
        }
        Map<String,Map<String,Integer>> products=new HashMap<>();
        Map<String,Integer> super1=new HashMap<>();
        super1.put("1",50);
        super1.put("2",10);
        products.put("super1",super1);
        TransportBL transportBL=new TransportBL(dateTime,"1","8",siteBL,
                getTransportDocumentBL(products),getWeight(products),ShiftBL.shiftType.Night );
        transportMap.add(transportBL);
    }
    public boolean CanUseTheTruck(String id,ShiftBL.shiftType type,LocalDateTime dateTime,String newDriver){
        TransportBL transportBL=findfTheTransportById(id,type,dateTime);
        if(transportBL==null){
            return  true;
        }
        String truck=transportBL.getTruck();
        Worker w=workerFacade.getWorker(newDriver);
        boolean canDrive=truckFacade.canDrive(truck,w.getLicenseTypes());
        return canDrive;
    }
    public TransportBL findfTheTransportById(String id,ShiftBL.shiftType type,LocalDateTime dateTime){
        TransportBL transportBL=null;
        for(TransportBL transportBL1:transportMap){
            if(transportBL1.getDriverName().equals(id)&&
            transportBL1.getShiftType().equals(type)&&
            isSameDate(transportBL1.getDateTime(),dateTime)){
                transportBL=transportBL1;
            }
        }
        return transportBL;
    }
    public boolean isSameDate(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        return dateTime1.toLocalDate().isEqual(dateTime2.toLocalDate());
    }
    public boolean canDrive(String id,String truck){
        Worker w=workerFacade.getWorker(id);
        boolean canDrive=truckFacade.canDrive(truck,w.getLicenseTypes());
        return canDrive;
    }
    public void DeleteAllTheData(){
        try {
            truckFacade.DeleteAllTheData();
            siteFacade.DeleteAllTheData();
            itemFacade.DeleteAllData();
            workerFacade.DeleteAllTheData();
            shiftFacade.DeleteAllTheData();
            RepositoryImp.getInstance().deleteAllTransports();
            RepositoryImp.getInstance().deleteAllDocumentItems();
        }catch (Exception e){
        }
    }
    public  void CreateData(){
        truckFacade.CreateData();
        siteFacade.CreateData();
        itemFacade.CreateData();
        workerFacade.LoadDefultData();
        workerFacade.CreateExapmle();
        shiftFacade.CreateExample();
        CreateTransport();
        CreateTransport1();
    }
    public void LoadDataAll(){
        truckFacade.LoadData();
        siteFacade.LoadData();
        itemFacade.LoadData();
        LoadData();
    }





}
