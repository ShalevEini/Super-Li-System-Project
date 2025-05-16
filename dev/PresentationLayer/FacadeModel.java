//package PresentationLayer;
//
//import DomainLayer.FacadeBL;
//import General.LicenseType;
//import General.Role;
//import PresentationLayer.ShipmentsPL.SiteModel;
//import PresentationLayer.ShipmentsPL.TransportModel;
//import PresentationLayer.ShipmentsPL.TruckModel;
//import PresentationLayer.WorkersModels.DriverModel;
//import PresentationLayer.WorkersModels.ShipmentManagerModel;
//import PresentationLayer.WorkersModels.SystemManagerModel;
//import PresentationLayer.WorkersModels.WorkerModel;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//public class FacadeModel {
//    private static FacadeModel instance = null;
//
//    private final FacadeBL facade;
//    private final String ADMIN_USERNAME = "admin";
//    private final String ADMIN_PASSWORD = "admin";
//    private final int ADMIN_ID = 1111;
//    private final String ADMIN_ADDRESS = "admin address";
//    private final String ADMIN_PHONE = "0501231234";
//
//    private FacadeModel() {
//        this.facade = FacadeBL.getInstance();
//    }
//
//    public static FacadeModel getInstance() {
//        if (instance == null) {
//            instance = new FacadeModel();
//        }
//        return instance;
//    }
//
//    public void clear() {
//        facade.clear();
//    }
//
////    public void loadExampleData() {
////        try {
////            facade.loadData();
////            System.out.println("✅ Example data loaded.");
////        } catch (Exception e) {
////            System.out.println("Failed to load example data: " + e.getMessage());
////        }
////    }
//
//    public void setAdmin() {
//        try {
//            SystemManagerModel admin = new SystemManagerModel(ADMIN_ID, ADMIN_USERNAME, ADMIN_ADDRESS, ADMIN_PHONE);
//            facade.addAdmin(admin.getId(), admin);
//            System.out.println("Admin added successfully.");
//        } catch (Exception e) {
//            System.out.println("Error setting admin: " + e.getMessage());
//        }
//    }
//
//    public void workerSignUp(int id, String name, String phoneNumber, String address, Role role, List<LicenseType> licenseTypes) {
//        try {
//            workerDetailsValidation(id, phoneNumber);
//            switch (role) {
//                case DRIVER -> {
//                    if (licenseTypes == null || licenseTypes.isEmpty()) {
//                        throw new IllegalArgumentException("Driver must have at least one license type.");
//                    }
//                    DriverModel driver = new DriverModel(id, name, address, phoneNumber, licenseTypes);
//                    facade.addWorker(driver);
//                }
//                case SHIPMENT_MANAGER -> {
//                    ShipmentManagerModel shipmentManager = new ShipmentManagerModel(id, name, address, phoneNumber);
//                    facade.addWorker(shipmentManager);
//                }
//                default -> throw new IllegalArgumentException("Invalid role: " + role);
//            }
//            System.out.println("Worker signed up successfully.");
//        } catch (Exception e) {
//            System.out.println("Error signing up worker: " + e.getMessage());
//        }
//    }
//
//    public void workerDetailsValidation(int id, String phoneNumber) {
//        if (id <= 0) {
//            throw new IllegalArgumentException("ID must be a positive integer.");
//        }
//        if (phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.startsWith("05")) {
//            throw new IllegalArgumentException("Phone number invalid. Must start with 05 and be 10 digits.");
//        }
//        facade.getWorker(id);
//    }
//
//    public void removeWorker(int id, Role role) {
//        try {
//            facade.removeWorker(id, role);
//            System.out.println("Worker removed successfully.");
//        } catch (Exception e) {
//            System.out.println("Error removing worker: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    public WorkerModel login(int userID, String password) { // New signature
//        try {
//            if (userID == ADMIN_ID) {
//                if (ADMIN_PASSWORD.equals(password)) {
//                    return facade.getWorker(userID);
//                } else {
//                    throw new IllegalArgumentException("Invalid password for admin.");
//                }
//            } else {
//                return facade.getWorker(userID);
//            }
//        } catch (Exception e) {
//            System.out.println("Error logging in: " + e.getMessage());
//            // Consider re-throwing a more specific login exception or returning null
//            // instead of the generic e, depending on how GUI_PL handles it.
//            throw e; // Or return null;
//        }
//    }
//
//    public void addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licenseTypes) {
//        try {
//            TruckModel truck = new TruckModel(licenseTypes, maxWeight, model, licensePlate);
//            facade.addTruck(truck);
//            System.out.println("Truck added successfully.");
//        } catch (Exception e) {
//            System.out.println("Error adding truck: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    public void removeTruck(String truckLicensePlate) {
//        try {
//            facade.removeTruck(truckLicensePlate);
//            System.out.println("Truck removed successfully.");
//        } catch (Exception e) {
//            System.out.println("Error removing truck: " + e.getMessage());
//            throw e;
//        }
//    }
////
////    public List<TransportModel> getShipmentsByDriver(int id) {
////        try {
////            return facade.getShipments(id);
////        } catch (Exception e) {
////            System.out.println("Error getting shipments: " + e.getMessage());
////            throw e;
////        }
////    }
//
//    public List<String> getOrigins() {
//        try {
//            return facade.getOrigins();
//        } catch (Exception e) {
//            System.out.println("Error getting origin addresses: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    public String getDriverName(int id) {
//        try {
//            return facade.getDriverName(id);
//        } catch (Exception e) {
//            System.out.println("Error getting worker name: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    public boolean canDriveTruck(int driverID, String truckLicensePlate) {
//        try {
//            return facade.canDriveTruck(driverID, truckLicensePlate);
//        } catch (Exception e) {
//            System.out.println("Error checking driver truck compatibility: " + e.getMessage());
//            return false;
//        }
//    }
//
//    public SiteModel getSiteByAddress(String address) {
//        try {
//            return facade.getSiteByAddress(address);
//        } catch (Exception e) {
//            System.out.println("Error retrieving site: " + e.getMessage());
//            throw e;
//        }
//    }
//
////    public boolean addShipment(TransportModel transportModel) {
////        try {
////            return facade.addShipment(transportModel);
////        } catch (Exception e) {
////            System.out.println("Error adding shipment: " + e.getMessage());
////            throw e;
////        }
////    }
//
//    public void removeItemsFromShipment(TransportModel transportModel, String address, String itemName, int quantity) {
//        try {
//            SiteModel site = getSiteByAddress(address);
//            facade.removeItemFromShipment(transportModel, address, itemName, quantity);
//            System.out.println("Items removed successfully.");
//        } catch (Exception e) {
//            System.out.println("Error removing items from shipment: " + e.getMessage());
//            throw e;
//        }
//    }
//
//    public TransportModel changeTruck(TransportModel transportModel, String truckPlate) {
//        try {
//            TruckModel truck = facade.getTruck(truckPlate);
//            if (truck != null) {
//                transportModel.setTruck(truckPlate);
//                System.out.println("Truck changed successfully.");
//                return transportModel;
//            } else {
//                System.out.println("Truck not found.");
//                return null;
//            }
//        } catch (Exception e) {
//            System.out.println("Error changing truck: " + e.getMessage());
//            return null;
//        }
//    }
//
//    public boolean isTruckAvailable(String licensePlate, LocalDateTime dateTime) {
//        try {
//            return facade.isTruckAvailable(licensePlate, dateTime);
//        } catch (Exception e) {
//            System.out.println("Error checking truck availability: " + e.getMessage());
//            return false;
//        }
//    }
//
//    public void removeSiteFromShipment(TransportModel transportModel, String address) {
//        try {
//            SiteModel site = getSiteByAddress(address);
//            if (site != null) {
//                transportModel.removeDestination(site);
//                System.out.println("Site removed successfully.");
//            } else {
//                System.out.println("Site not found.");
//            }
//        } catch (Exception e) {
//            System.out.println("Error removing site from shipment: " + e.getMessage());
//        }
//    }
//
////    public List<String> getDestinationAddresses(TransportModel transportModel) {
////        try {
////            return facade.getDestinationAddresses(transportModel);
////        } catch (Exception e) {
////            System.out.println("Error getting destination addresses: " + e.getMessage());
////            return List.of();
////        }
////    }
//
//    public TruckModel getTruck(String truckPlate) {
//        try {
//            return facade.getTruck(truckPlate);
//        } catch (Exception e) {
//            System.out.println("Error retrieving truck: " + e.getMessage());
//            return null;
//        }
//    }
//
//    public List<String> getAvailableTrucks(LocalDateTime dateTime, int weight) {
//        try {
//            return facade.getAvailableTrucks(dateTime, weight);
//        } catch (Exception e) {
//            System.out.println("Error retrieving available trucks: " + e.getMessage());
//            return List.of();
//        }
//    }
////    public List<TransportModel> getAllShipmentsForManagerView() {
////        try {
////            return facade.getAllTransportsForManager();
////        } catch (Exception e) {
////            System.out.println("Error getting all shipments: " + e.getMessage());
////            return new ArrayList<>();
////        }
////    }
//    public List<String> getAllSites() {
//        try {
//            return facade.getAllSites();
//        } catch (Exception e) {
//            System.out.println("Error retrieving all sites: " + e.getMessage());
//            return List.of();
//        }
//    }
//}
