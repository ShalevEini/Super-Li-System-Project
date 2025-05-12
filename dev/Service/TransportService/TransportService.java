package Service.TransportService;

import DomainLayer.*;
import DomainLayer.ShipmentsBL.*;
import Service.BranchSL;
import Service.Result;
import Service.WorkerSL;

import java.time.LocalDateTime;
import java.util.*;

public class TransportService {
    private TransportFacade transportFacade;
    public  TransportService(TransportFacade transportFacade){
        this.transportFacade=transportFacade;
    }
    public Result<TransportSL> addTransport(ShiftBL.shiftType type, String Branch, LocalDateTime date
            , String truckLicensePlate, String driverID, Map<String, Map<String,Integer>>destinations, String site) {
        try {
            TransportBL transportBL=transportFacade.AddTransport(driverID,truckLicensePlate,type,date,destinations,site);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }

    public Result<TransportSL> removeTransport(String workerId, String Branch, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.removeTransport(workerId,localDateTime,truckLicensePlate,type);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> addTransportItem(Integer num,String site,String Product,String workerId,String Branch,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.addTransportItem(Branch,num, site, Product, workerId, localDateTime, truckLicensePlate, type);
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
    public Result<TransportSL> findTransport(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type) {
        try {
            TransportBL transportBL=transportFacade.findTransport(workerId,localDateTime,truckLicensePlate,type);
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
    public Result<List<TruckSL>> getAvailableTruck(LocalDateTime date,ShiftBL.shiftType type) {
        try {

            List<TruckBL> transportMapBL=transportFacade.getAvailableTruck(date,type);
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
    public Result<TransportSL> changeTruck(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type,String newLicensePlate) {
        try {
            TransportBL transportBL=transportFacade.changeTruck(workerId,localDateTime,truckLicensePlate,type,newLicensePlate);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<TransportSL> changeDriver(String workerId, String branchName, LocalDateTime localDateTime, String truckLicensePlate, ShiftBL.shiftType type,String newWorker) {
        try {
            TransportBL transportBL=transportFacade.changeDriver(workerId,branchName,localDateTime,truckLicensePlate,type,newWorker);
            TransportSL transportSL=new TransportSL(transportBL);
            return new Result<>(transportSL);
        } catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }

}
