package DomainLayer.ShipmentsBL;

import DataAccessLayer.Transport.LicenseTruckController;
import DataAccessLayer.Transport.LicenseTruckDAO;
import DataAccessLayer.Transport.TruckController;
import DataAccessLayer.Transport.TruckDAO;
import General.LicenseType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TruckFacade {
    private  Map<String, TruckBL> trucks = new HashMap<>();//license_plate-truck
    private TruckController controller=new TruckController();
    private LicenseTruckController licenseTruckController=new LicenseTruckController();
    public TruckFacade() {
        LoadData();
    }
    public TruckBL addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licensesRequired) {
        if(trucks.containsKey(licensePlate)){
            throw new IllegalArgumentException("Truck already exists.");
        }
        if(maxWeight<=0){
            throw new IllegalArgumentException("Max weight must be greater than 0.");
        }
        TruckBL truckBL = new TruckBL(licensePlate, model, maxWeight, licensesRequired);

        trucks.put(licensePlate, truckBL);
        return truckBL;
    }
    public  TruckBL removeTruck(String licensePlate) {
        if(!trucks.containsKey(licensePlate)){
            throw new IllegalArgumentException("Truck does not exist.");
        }
        TruckBL truckBL = trucks.get(licensePlate);
        try{
            controller.deleteTruck(licensePlate);
            licenseTruckController.deleteLicensesByTruck(licensePlate);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        trucks.remove(licensePlate);
        return truckBL;
    }
    public TruckBL getTruck(String licensePlate) {
        if(!trucks.containsKey(licensePlate)){
            throw new IllegalArgumentException("Truck does not exist.");
        }
        return trucks.get(licensePlate);
    }
    public boolean canDrive(String licensePlate,List<LicenseType> licensesRequired) {
        if(!trucks.containsKey(licensePlate)){
            throw new IllegalArgumentException("Truck does not exist.");
        }
        TruckBL truckBL = trucks.get(licensePlate);
        List<LicenseType> licensesRequiredCopy = truckBL.getTruckLicenseTypes();
        for(LicenseType licenseType : licensesRequired){
            if(licensesRequiredCopy.contains(licenseType)){
                return  true;
            }
        }
        return false;
    }
    public List<TruckBL> getTruck() {
        return new ArrayList<>(trucks.values());
    }
    public void LoadData(){
        List<TruckDAO> truckDAOList=controller.getAllTrucks();
        for(TruckDAO truckDAO:truckDAOList){
            TruckBL truckBL=new TruckBL(truckDAO);
            try{
                List<LicenseTruckDAO> list=licenseTruckController.getLicensesByTruck(truckDAO.getLicenseNumber());
                List<LicenseType> licenseTypes=new ArrayList<>();
                for(LicenseTruckDAO licenseTruckDAO:list){
                    licenseTypes.add(licenseTruckDAO.getLicenseType());
                }
                truckBL.setLicensesRequired(licenseTypes);

            }catch (Exception e){
                throw new RuntimeException(e.getMessage());
            }
            System.out.println(truckBL.toString());
            trucks.put(truckBL.getLicenseNumber(),truckBL);
        }
    }
}
