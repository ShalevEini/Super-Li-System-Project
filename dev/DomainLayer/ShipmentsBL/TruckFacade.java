package DomainLayer.ShipmentsBL;

import General.LicenseType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TruckFacade {
    private  Map<String, TruckBL> trucks = new HashMap<>();//license_plate-truck
    public TruckFacade() {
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
}
