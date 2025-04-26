package PresentationLayer;

import DomainLayer.FacadeBL;
import General.LicenseType;
import General.Role;
import PresentationLayer.ShipmentsPL.SiteModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.ShipmentsPL.TruckModel;
import PresentationLayer.WorkersModels.DriverModel;
import PresentationLayer.WorkersModels.ShipmentManagerModel;
import PresentationLayer.WorkersModels.SystemManagerModel;
import PresentationLayer.WorkersModels.WorkerModel;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class FacadeModel {
    private static FacadeModel instance = null;

    private final FacadeBL facadeBL;
    private final String ADMIN_U="admin";
    private final int ADMIN_ID= 1111;
    private final String ADMIN_ADD="admin address";
    private final String ADMIN_PHONE="0501231234";


    private FacadeModel() {
        this.facadeBL = FacadeBL.getInstance();
    }

    public static FacadeModel getInstance() {
        if (instance == null) {
            instance = new FacadeModel();
        }
        return instance;
    }

    public void clear() {
        facadeBL.clear();
    }

    public void setAdmin() {
        try{
            SystemManagerModel admin = new SystemManagerModel(ADMIN_ID, ADMIN_U, ADMIN_ADD, ADMIN_PHONE);
            facadeBL.addAdmin(admin.getId(), admin);
            System.out.println("Admin added successfully.");
        } catch (Exception e) {
            System.out.println("Error setting admin: " + e.getMessage());
        }
    }

    public void workerSignUp(int id, String name, String phoneNumber, String address , Role role, List<LicenseType> licenseTypes) {
        try {
            workerDetailsValidation(id, phoneNumber);
            switch (role){
                case DRIVER -> {
                    if(licenseTypes == null || licenseTypes.isEmpty()) {
                        throw new IllegalArgumentException("Driver must have at least one license type.");
                    }
                    DriverModel driver = new DriverModel(id, name, address, phoneNumber, licenseTypes);
                    facadeBL.addWorker(driver);
                }
                case SHIPMENT_MANAGER -> {
                    ShipmentManagerModel shipmentManager = new ShipmentManagerModel(id, name, address, phoneNumber);
                    facadeBL.addWorker(shipmentManager);
                }
                default -> throw new IllegalArgumentException("Invalid role: " + role);
            }
            System.out.println("Worker signed up successfully.");
        } catch (Exception e) {
            System.out.println("Error signing up worker: " + e.getMessage());
        }
    }

    public void workerDetailsValidation(int id, String phoneNumber) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer.");
        }
        if (phoneNumber.isEmpty() || !phoneNumber.startsWith("05")) {
            throw new IllegalArgumentException("Phone number invalid. Must start with 05 and be 10 digits.");
        }
        if(facadeBL.getWorker(id) != null) {
            throw new IllegalArgumentException("Worker already exists.");
        }
    }

    public void removeWorker(int id, Role role){
        try {
            facadeBL.removeWorker(id, role);
            System.out.println("Worker removed successfully.");
        } catch (Exception e) {
            System.out.println("Error removing worker: " + e.getMessage());
            throw e;
        }
    }

    public WorkerModel login(int userID){
        try {
            return facadeBL.getWorker(userID);
        } catch (Exception e) {
            System.out.println("Error logging in: " + e.getMessage());
            throw e;
        }
    }

    public void addTruck(String licensePlate, String model, int maxWeight, List<LicenseType> licenseTypes) {
        try {
            TruckModel truck = new TruckModel(licenseTypes, maxWeight, model, licensePlate);
            facadeBL.addTruck(truck);
            System.out.println("Truck added successfully.");
        } catch (Exception e) {
            System.out.println("Error adding truck: " + e.getMessage());
            throw e;
        }
    }

    public void removeTruck(int truckLicensePlate) {
        try {
            facadeBL.removeTruck(truckLicensePlate);
            System.out.println("Truck removed successfully.");
        } catch (Exception e) {
            System.out.println("Error removing truck: " + e.getMessage());
            throw e;
        }
    }

    public List<TransportModel> getShipmentsByDriver(int id) {
        try {
            return facadeBL.getShipments(id);
        } catch (Exception e) {
            System.out.println("Error getting shipments: " + e.getMessage());
            throw e;
        }
    }

    public List<String> getOrigins(){
        try {
            return facadeBL.getOrigins();
        } catch (Exception e) {
            System.out.println("Error getting origin addresses: " + e.getMessage());
            throw e;
        }
    }

    public String getDriverName(int id) {
        try {
            return facadeBL.getDriverName(id);
        } catch (Exception e) {
            System.out.println("Error getting workers: " + e.getMessage());
            throw e;
        }
    }

    public boolean canDriveTruck(int driverID, String truckLicensePlate) {
        try {
            return facadeBL.canDriveTruck(driverID, truckLicensePlate);
        } catch (Exception e) {
            System.out.println("Error checking if driver can drive truck: " + e.getMessage());
            return false;
        }
    }


    public SiteModel getSiteByAddress(String address) {
        try {
            return facadeBL.getSiteByAddress(address);
        } catch (Exception e) {
            System.out.println("Error getting site by address: " + e.getMessage());
            throw e;
        }
    }

    public boolean addShipment(TransportModel transportModel){
        try {
            return facadeBL.addShipment(transportModel);
        } catch (Exception e) {
            System.out.println("Error adding shipment: " + e.getMessage());
            throw e;
        }
    }

    public void removeItemsFromShipment(TransportModel transportModel, String address, String itemName, int quantity) {
        try {
            SiteModel site = getSiteByAddress(address);
            facadeBL.removeItemFromShipment(transportModel, address, itemName, quantity);
            System.out.println("Items removed successfully.");
        } catch (Exception e) {
            System.out.println("Error removing items from shipment: " + e.getMessage());
            throw e;
        }
    }

    public TransportModel changeTruck(TransportModel transportModel, String truckPlate) {
        try {
            TruckModel truck = facadeBL.getTruck(truckPlate);
            if(truck != null) {
                transportModel.setTruck(truckPlate);
                System.out.println("Truck changed successfully.");
                return transportModel;
            }
            else {
                System.out.println("Truck not found.");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error changing truck: " + e.getMessage());
            return null;
        }
    }


    public boolean isTruckAvailable(String licensePlate, LocalDateTime dateTime) {
        try {
            return facadeBL.isTruckAvailable(licensePlate, dateTime);
        } catch (Exception e) {
            System.out.println("Error checking truck availability: " + e.getMessage());
            return false;
        }
    }

    public void removeSiteFromShipment(TransportModel transportModel, String address) {
        try {
            SiteModel site = getSiteByAddress(address);
            if (site != null) {
               transportModel.removeDestination(site);
               System.out.println("Site removed successfully.");
            }
            else
                System.out.println("Site not found.");
        } catch (Exception e) {
            System.out.println("Error removing site from shipment: " + e.getMessage());
        }
    }



    public List<String> getDestinationAddresses(TransportModel transportModel) {
        try {
            return facadeBL.getDestinationAddresses(transportModel);
        } catch (Exception e) {
            System.out.println("Error getting destination address: " + e.getMessage());
            return List.of();
        }
    }

    //ITEMS AT DESTINATION


    public TruckModel getTruck(String truckPlate) {
        try {
            return facadeBL.getTruck(truckPlate);
        } catch (Exception e) {
            System.out.println("Error getting truck: " + e.getMessage());
            return null;
        }
    }

    public List<String> getAvailableTrucks(LocalDateTime dateTime, int weight) {
        try {
            return facadeBL.getAvailableTrucks(dateTime, weight);
        } catch (Exception e) {
            System.out.println("Error getting available trucks: " + e.getMessage());
            return List.of();
        }
    }


    public List<String> getAllSites() {
        try {
            return facadeBL.getAllSites();
        } catch (Exception e) {
            System.out.println("Error getting all sites: " + e.getMessage());
            return List.of();
        }
    }
}
