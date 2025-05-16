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
//        LoadData();
    }
    public TruckBL addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight) {
        if(trucks.containsKey(licensePlate)){
            throw new IllegalArgumentException("Truck already exists.");
        }
        if(maxWeight<=0){
            throw new IllegalArgumentException("Max weight must be greater than 0.");
        }
        TruckBL truckBL = new TruckBL(licensePlate, model, maxWeight, licensesRequired, truckWeight);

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
    public List<TruckBL> getLicensesRequired() {
        return new ArrayList<TruckBL>(trucks.values());
    }
    public void DeleteAllTheData(){
        trucks=new HashMap<>();
        controller.deleteAllData();
        try {
            licenseTruckController.deleteAllLicenses();

        }catch (Exception e){

        }

    }
    public  void CreateData(){
        List<LicenseType> licenseTypes1=new ArrayList<>();
        List<LicenseType> licenseTypes2=new ArrayList<>();
        List<LicenseType> licenseTypes3=new ArrayList<>();
        List<LicenseType> licenseTypes4=new ArrayList<>();
        List<LicenseType> licenseTypes5=new ArrayList<>();

        licenseTypes1.add(LicenseType.A);

        licenseTypes2.add(LicenseType.A);
        licenseTypes2.add(LicenseType.B);

        licenseTypes3.add(LicenseType.A);
        licenseTypes3.add(LicenseType.B);
        licenseTypes3.add(LicenseType.C);

        licenseTypes4.add(LicenseType.A);
        licenseTypes4.add(LicenseType.B);
        licenseTypes4.add(LicenseType.C);
        licenseTypes4.add(LicenseType.D);

        licenseTypes5.add(LicenseType.D);

        addTruck("1","1",1000,licenseTypes1,200);
        addTruck("2","2",2000,licenseTypes2,300);
        addTruck("3","3",3000,licenseTypes3,400);
        addTruck("4","4",4000,licenseTypes4,500);
        addTruck("5","5",5000,licenseTypes5,600);


    }
}
