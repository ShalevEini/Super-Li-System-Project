package DomainLayer;
import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.ShipmentsBL.TruckBL;
import DomainLayer.WorkersBL.DriverBL;
import DomainLayer.WorkersBL.ShipmentManagerBL;
import DomainLayer.WorkersBL.SystemManagerBL;
import DomainLayer.WorkersBL.WorkerBL;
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
import java.util.*;

public class FacadeBL {

    //Singleton
    private static FacadeBL instance = null;

    private final Hashtable<Integer, TransportBL> transports = new Hashtable<>();//id-transport
    private final Map<String, TruckBL> trucks = new HashMap<>();//license_plate-truck
    private final Map<Integer, WorkerBL> workers = new HashMap<>();//id-worker
    private final Map<String, SiteModel> sites = new HashMap<>();//address-site

    private FacadeBL() {
        // Private constructor to prevent instantiation
    }
    public static FacadeBL getInstance() {
        if (instance == null) {
            instance = new FacadeBL();
        }
        return instance;
    }

    public void clear() {
        transports.clear();
        trucks.clear();
        workers.clear();
        sites.clear();
    }
    public TransportBL addTransport(int id, TransportBL transport) {
        if(transports.containsKey(id))
            throw new RuntimeException("Transport already exists.");
        transports.put(id, transport);
        return transport;
    }

    public TransportBL getTransport(int id) {
        if(!transports.containsKey(id))
            throw new RuntimeException("Transport not found.");
        return transports.get(id);
    }

    public void removeTransport(int id) {
        if(!transports.containsKey(id))
            throw new RuntimeException("Transport not found.");
        transports.remove(id);
    }

    public void addAdmin(int id, SystemManagerModel admin) {
        SystemManagerBL systemManagerBL = new SystemManagerBL(admin);
        if(workers.containsKey(id))
            throw new RuntimeException("Admin already exists.");
        workers.put(id, systemManagerBL);
    }

    public void addWorker(WorkerModel worker) {
        if(workers.containsKey(worker.getId()))
            throw new RuntimeException("Worker already exists.");
        WorkerBL workerBL;
        switch (worker.getRole()){
            case DRIVER -> {
                workerBL = new DriverBL((DriverModel) worker);
            }
            case SHIPMENT_MANAGER -> {
                workerBL = new ShipmentManagerBL((ShipmentManagerModel) worker);
            }
            case SYSTEM_MANAGER -> {
                workerBL = new SystemManagerBL((SystemManagerModel) worker);
            }
            default -> throw new IllegalArgumentException("Invalid role: " + worker.getRole());
        }
        workers.put(worker.getId(), workerBL);
    }

    public void removeWorker(int id, Role role) {
        WorkerBL worker = workers.get(id);
        if(worker == null)
            throw new RuntimeException("Worker not found.");
        if(worker.getRole() != role)
            throw new RuntimeException("Worker role mismatch.");
        workers.remove(id);
    }

    public WorkerModel getWorker(int userID) {
        WorkerBL worker = workers.get(userID);

    }

    public SiteModel getSiteByAddress(String address) {
    }

    public List<String> getDestinationAddresses(TransportModel transportModel) {
    }

    public void addTruck(TruckModel truck) {
    }

    public void removeTruck(int truckLicensePlate) {
    }

    public String getDriverName(int id) {
    }

    public boolean addShipment(TransportModel transportModel) {
    }

    public List<String> getOrigins() {
    }

    public List<TransportModel> getShipments(int id) {
    }

    public void removeItemFromShipment(SiteModel site, String itemName, int quantity) {
    }

    public boolean isTruckAvailable(int licensePlate, LocalDateTime dateTime) {
    }


    public TruckModel getTruck(int truckPlate) {
    }

    public boolean canDriveTruck(int driverID, int truckLicensePlate) {
    }
}
