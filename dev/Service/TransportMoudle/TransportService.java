package Service.TransportMoudle;

import DomainLayer.Site.SiteBL;
import DomainLayer.Transport.TransportBL;
import DomainLayer.Transport.TransportFacade;
import DomainLayer.Truck.TruckBL;
import DomainLayer.Branch.BranchBL;
import DomainLayer.Shift.ShiftBL;
import DomainLayer.Worker.Worker;
import Service.WorkerMoudle.BranchSL;
import Service.WorkerMoudle.Result;
import Service.WorkerMoudle.WorkerSL;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

public class TransportService {
    private TransportFacade transportFacade;
    public  TransportService(TransportFacade transportFacade){
        this.transportFacade=transportFacade;
    }
    public Result<TransportSL> addTransport(ShiftBL.shiftType type, LocalDateTime date
            , String truckLicensePlate, String driverID, Map<String, Map<String,Integer>>destinations, String site) {
        try {
            TransportBL transportBL=transportFacade.AddTransport(driverID,truckLicensePlate,type,date,destinations,site);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }

    public Result<TransportSL> removeTransport(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.removeTransport(workerId,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> addTransportItem(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.addTransportItem(Branch,num, Product, workerId, localDateTime, truckLicensePlate, type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> removeTransportItem(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.removeTransportItem(num, Product, workerId, Branch, localDateTime, truckLicensePlate, type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> findTransport(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.findTransport(workerId,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> findTransportById(String workerId, LocalDateTime localDateTime, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.findfTheTransportById(workerId,type,localDateTime);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<TransportSL>> getTransportMap() {
        try {

            List<TransportBL> transportMapBL=transportFacade.getTransportMap();
            List<TransportSL> transportSLS=new ArrayList<>();
            for (TransportBL  transportBL: transportMapBL){
                TransportSL transportSL=new TransportSL(transportBL);
                transportSLS.add(transportSL);
            }
            return  new Result<>(transportSLS);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<TransportSL>> getTransportList(String id) {
        try {
            List<TransportBL> transportMapBL=transportFacade.getTransportList(id);
            List<TransportSL> transportSLS=new ArrayList<>();
            for (TransportBL  transportBL: transportMapBL){
                TransportSL transportSL=new TransportSL(transportBL);
                transportSLS.add(transportSL);
            }
            return  new Result<>(transportSLS);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<TruckSL>> getAvailableTruck(LocalDateTime date, ShiftBL.shiftType type, Map<String,Map<String,Integer>> products) {
        try {

            List<TruckBL> transportMapBL=transportFacade.getAvailableTruck(date,type,products);
            List<TruckSL> transportSLS=new ArrayList<>();
            for (TruckBL  transportBL: transportMapBL){
                TruckSL transportSL=new TruckSL(transportBL);
                transportSLS.add(transportSL);
            }
            return  new Result<>(transportSLS);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<TruckSL>> getAvailableTruckWeight(LocalDateTime date,ShiftBL.shiftType type,double weight) {
        try {

            List<TruckBL> transportMapBL=transportFacade.getAvailableTruckWeight(date,type,weight);
            List<TruckSL> transportSLS=new ArrayList<>();
            for (TruckBL  transportBL: transportMapBL){
                TruckSL transportSL=new TruckSL(transportBL);
                transportSLS.add(transportSL);
            }
            return  new Result<>(transportSLS);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<WorkerSL>> getAvailableWorker(String branchBL,LocalDateTime date,ShiftBL.shiftType type,String Truck){
        try {

            List<Worker> transportMapBL=transportFacade.getAvailableWorker(branchBL,date,type,Truck);
            List<WorkerSL> transportSLS=new ArrayList<>();
            for (Worker  transportBL: transportMapBL){
                WorkerSL transportSL=new WorkerSL(transportBL);
                transportSLS.add(transportSL);
            }
            return  new Result<>(transportSLS);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> changeTruck(String workerId, LocalDateTime localDateTime
            , String truckLicensePlate, ShiftBL.shiftType type,String newLicensePlate) {
        try {
            TransportBL transportBL=transportFacade.changeTruck(workerId,localDateTime,truckLicensePlate,type,newLicensePlate);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> changeDriver(String workerId, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type,String newWorker) {
        try {
            TransportBL transportBL=transportFacade.changeDriver(workerId,localDateTime,truckLicensePlate,type,newWorker);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public  Result<Boolean> canRemove(String id,Date date,ShiftBL.shiftType type){
        try {
            LocalDateTime localDateTime = date.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
            Boolean CanRemove=transportFacade.canRemove(id,type,localDateTime);
            return  new Result<Boolean>(CanRemove);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public  Result<Boolean> getAvilableWorker(LocalDateTime date,ShiftBL.shiftType type,String workerId,String truck){
        try {

            Boolean CanRemove=transportFacade.getAvilableWorker(date, type, workerId, truck);
            return  new Result<Boolean>(CanRemove);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public  Result<Boolean> canUseTheTruck(String truck,LocalDateTime date,ShiftBL.shiftType type,Map<String,Map<String,Integer>> product){
        try {
            Boolean CanRemove=transportFacade.canUseTheTruck(truck,date,type,product);
            return  new Result<Boolean>(CanRemove);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> canDrive(String id,String truck){
        try {
            Boolean canDrive=transportFacade.canDrive(id,truck);
            return  new Result<Boolean>(canDrive);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<List<SiteSL>> LegalSites(Date date, ShiftBL.shiftType type){
        try {
            List<SiteBL> list=transportFacade.LegalSites(date,type);
            List<SiteSL> list1=new ArrayList<>();
            for(SiteBL siteBL:list){
                list1.add(new SiteSL(siteBL));
            }
            return new Result<>(list1);
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
    public Result<List<BranchSL>> LegalBranches(Date date,ShiftBL.shiftType type){
        try {
            List<BranchBL> list=transportFacade.LegalBranches(date,type);
            List<BranchSL> list1=new ArrayList<>();
            for(BranchBL branchBL:list){
                list1.add(new BranchSL(branchBL));
            }
            return new Result<>(list1);
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
    }
    public void LoadData(){
        try {
            transportFacade.LoadDataAll();
        }catch (Exception e){

        }
    }

}
