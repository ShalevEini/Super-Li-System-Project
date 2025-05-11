package Service.TransportService;

import DomainLayer.BranchBL;
import DomainLayer.BranchFacade;
import DomainLayer.ShiftBL;
import DomainLayer.ShipmentsBL.*;
import DomainLayer.WorkerFacade;
import Service.BranchSL;
import Service.Result;

import java.time.LocalDateTime;
import java.util.*;

public class TransportService {
    private TransportFacade transportFacade;
    public  TransportService(WorkerFacade workerFacade, SiteFacade facade, ItemFacade itemFacade, BranchFacade branchFacade, TruckFacade truckFacade){
        this.transportFacade=new TransportFacade(truckFacade,itemFacade,facade,workerFacade,branchFacade);
    }
    public Result<TransportSL> addTransport(ShiftBL.shiftType type, String Branch, Date date
            , String truckLicensePlate, String driverID, Map<String, Map<String,Integer>>destinations, String site) {
        try {
            TransportBL transportBL=transportFacade.AddTransport(type,Branch,date,truckLicensePlate,driverID,destinations,site);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }

    public Result<TransportSL> removeTransport(String workerId, String Branch, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.removeTransport(workerId,Branch,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> addTransportItem(Integer num,String site,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.addTransportItem(num, site, Product, workerId, Branch, localDateTime, truckLicensePlate, type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> removeTransportItem(Integer num,String site,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.removeTransportItem(num, site, Product, workerId, Branch, localDateTime, truckLicensePlate, type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> findTransportItem(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.findTransport(workerId,branchName,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<Map<BranchSL,List<TransportSL>>> getTransportMap() {
        try {

            Map<BranchBL,List<TransportBL>> transportMapBL=transportFacade.getTransportMap();
            Map<BranchSL,List<TransportSL>> branchSLListMap=new HashMap<>();
            for(Map.Entry<BranchBL,List<TransportBL>> entry: transportMapBL.entrySet()){
                List<TransportSL> transportSLS=new ArrayList<>();
                for (TransportBL  transportBL: entry.getValue()){
                    TransportSL transportSL=new TransportSL(transportBL);
                    transportSLS.add(transportSL);
                }
                BranchSL branchSL=new BranchSL(entry.getKey());
                branchSLListMap.put(branchSL,transportSLS);
            }
            return  new Result<>(branchSLListMap);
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
    public Result<List<TruckSL>> getAvailableTruck(String branchBL,LocalDateTime date,ShiftBL.shiftType type) {
        try {

            List<TruckBL> transportMapBL=transportFacade.getAvailableTruck(branchBL,date,type);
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
    public Result<TransportSL> changeTruck(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.changeTruck(workerId,branchName,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> changeDriver(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.changeDriver(workerId,branchName,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }

}
