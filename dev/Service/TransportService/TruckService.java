package Service.TransportService;

import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.TruckBL;
import DomainLayer.ShipmentsBL.TruckFacade;
import General.LicenseType;
import Service.Result;

import java.util.ArrayList;
import java.util.List;

public class TruckService {
    private TruckFacade truckFacade;
    public  TruckService(TruckFacade truckFacade){
        this.truckFacade=truckFacade;
    }
    public Result<TruckSL> addTruck(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight){
        try {
            TruckBL truckBL=truckFacade.addTruck(licenseNumber,model,maxWeight,licensesRequired,truckWeight);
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
    public Result<List<TruckSL>> getAllTrucks(){
        try {
            List<TruckBL> truckBLS=truckFacade.getTruck();
            List<TruckSL> truckSLS=new ArrayList<>();
            for(TruckBL truckBL:truckBLS){
                truckSLS.add(new TruckSL(truckBL));
            }
            return new Result<>(truckSLS);
        }catch (Exception e){
            Result<List<TruckSL>> result=new Result<>(e.getMessage());
            return  result;
        }
    }
}
