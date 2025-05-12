package Service.TransportService;

import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.TruckBL;
import DomainLayer.ShipmentsBL.TruckFacade;
import General.LicenseType;
import Service.Result;

import java.util.List;

public class TruckService {
    private TruckFacade truckFacade;
    public  TruckService(TruckFacade truckFacade){
        this.truckFacade=truckFacade;
    }
    public Result<TruckSL> addTruck(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired){
        try {
            TruckBL truckBL=truckFacade.addTruck(licenseNumber,model,maxWeight,licensesRequired);
            TruckSL truckSL =new TruckSL(truckBL);
            return new Result<>(truckSL);
        }catch (Exception e){
            Result<TruckSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<TruckSL> removeTruck(String licenseNumber){
        try {
            TruckBL truckBL=truckFacade.removeTruck(licenseNumber);
            TruckSL truckSL =new TruckSL(truckBL);
            return new Result<>(truckSL);
        }catch (Exception e){
            Result<TruckSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<TruckSL> getTruck(String licenseNumber){
        try {
            TruckBL truckBL=truckFacade.getTruck(licenseNumber);
            TruckSL truckSL =new TruckSL(truckBL);
            return new Result<>(truckSL);
        }catch (Exception e){
            Result<TruckSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
}
