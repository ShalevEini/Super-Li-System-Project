package DomainLayer;
import DomainLayer.ShipmentsBL.*;
import DomainLayer.WorkersBL.DriverBL;
import DomainLayer.WorkersBL.ShipmentManagerBL;
import DomainLayer.WorkersBL.SystemManagerBL;
import DomainLayer.WorkersBL.WorkerBL;
import General.LicenseType;
import General.Role;
import PresentationLayer.ShipmentsPL.*;
import PresentationLayer.WorkersModels.DriverModel;
import PresentationLayer.WorkersModels.ShipmentManagerModel;
import PresentationLayer.WorkersModels.SystemManagerModel;
import PresentationLayer.WorkersModels.WorkerModel;

import java.time.LocalDateTime;
import java.util.*;

public class FacadeBL {

    //Singleton
    private static FacadeBL instance = null;

    private int transportCounter = 0;
    private final Hashtable<Integer, TransportBL> transports = new Hashtable<>();//id-transport
    private final Map<String, TruckBL> trucks = new HashMap<>();//license_plate-truck
    private final Map<Integer, WorkerBL> workers = new HashMap<>();//id-worker
    private final Map<String, SiteBL> sites = new HashMap<>();//address-site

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
            throw new IllegalArgumentException("Transport already exists.");
        transports.put(id, transport);
        return transport;
    }

    public TransportBL getTransport(int id) {
        if(!transports.containsKey(id))
            throw new IllegalArgumentException("Transport not found.");
        return transports.get(id);
    }

    public void removeTransport(int id) {
        if(!transports.containsKey(id))
            throw new IllegalArgumentException("Transport not found.");
        transports.remove(id);
    }

    public void addAdmin(int id, SystemManagerModel admin) {
        SystemManagerBL systemManagerBL = new SystemManagerBL(admin);
        if(workers.containsKey(id))
            throw new IllegalArgumentException("Admin already exists.");
        workers.put(id, systemManagerBL);
    }

    public void addWorker(WorkerModel worker) {
        if(workers.containsKey(worker.getId()))
            throw new IllegalArgumentException("Worker already exists.");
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
            throw new IllegalArgumentException("Worker not found.");
        if(worker.getRole() != role)
            throw new IllegalArgumentException("Worker role mismatch.");
        workers.remove(id);
    }

    public WorkerModel getWorker(int userID) {
        WorkerBL worker = workers.get(userID);
        if(worker == null)
            throw new IllegalArgumentException("Worker not found.");
        if(worker.getRole() == Role.DRIVER)
            return new DriverModel(worker.getId(), worker.getName(), worker.getAddress(), worker.getPhoneNumber(), ((DriverBL) worker).getLicenses());
        else if(worker.getRole() == Role.SHIPMENT_MANAGER)
            return new ShipmentManagerModel(worker.getId(), worker.getName(), worker.getAddress(), worker.getPhoneNumber());
        else
            return new SystemManagerModel(worker.getId(), worker.getName(), worker.getAddress(), worker.getPhoneNumber());

    }

    public SiteModel getSiteByAddress(String address) {
        for (SiteBL site : sites.values()) {
            if (site.getAddress().equals(address)) {
                return new SiteModel(site.getAddress(), site.getPhoneNumber(), site.getContactPerson());
            }
        }
        throw new IllegalArgumentException("Site not found.");
    }

    public List<String> getDestinationAddresses(TransportModel transportModel) {
        List<String> destinationAddresses = new ArrayList<>();
        for (TransportDocumentModel document : transportModel.getDestinations()) {
            SiteModel destination = document.getDestination();
            if (destination != null) {
                String address = destination.getAddress();
                if (!destinationAddresses.contains(address)) {
                    destinationAddresses.add(address);
                }
            }
        }
        return destinationAddresses;
    }

    public void addTruck(TruckModel truck) {
        TruckBL truckBL = new TruckBL(truck);
        if(trucks.containsKey(truck.getLicensePlate()))
            throw new IllegalArgumentException("Truck already exists.");
        trucks.put(truck.getLicensePlate(), truckBL);
    }

    public void removeTruck(int truckLicensePlate) {
        trucks.remove(truckLicensePlate);
    }

    public String getDriverName(int id) {
        WorkerBL worker = workers.get(id);
        if(worker == null)
            throw new IllegalArgumentException("Driver not found.");
        if(worker.getRole() != Role.DRIVER)
            throw new IllegalArgumentException("Worker is not a driver.");
        return worker.getName();
    }

    public boolean addShipment(TransportModel transportModel) {
        boolean isGood;
        try{
            isGood= isShipmentValid(transportModel);
            TransportBL transportBL = new TransportBL(transportModel);
            transports.put(transportCounter, transportBL);
            transportCounter++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding shipment: " + e.getMessage());
            isGood = false;
        }
        return isGood;
    }

    public boolean isShipmentValid(TransportModel transportModel) {
        if(transportModel.getDateTime() == null) {
            throw new IllegalArgumentException("Date and Time cannot be null.");
        }
        if (transportModel.getTruck().isEmpty() || transportModel.getTruck() == null) {
            throw new IllegalArgumentException("License plate cannot be empty or null.");
        }
        if (transportModel.getDriver().isEmpty() || transportModel.getDriver() == null) {
            throw new IllegalArgumentException("Driver name cannot be empty.");
        }
        if (transportModel.getSource() == null) {
            throw new IllegalArgumentException("Source cannot be null.");
        }
        if (transportModel.getShipmentWeight() <= 0){
            throw new IllegalArgumentException("Weight has to be ≥0");
        }
        if (transportModel.getDestinations().isEmpty() || transportModel.getDestinations() == null) {
            throw new IllegalArgumentException("Destinations cannot be empty or null.");
        }
        for (TransportDocumentModel destination : transportModel.getDestinations()) {
            if (destination.getDestination() == null) {
                throw new IllegalArgumentException("Destination cannot be null.");
            }
            if (destination.getItems() == null || destination.getItems().isEmpty()) {
                throw new IllegalArgumentException("Item list cannot be null or empty.");
            }
        }
        TruckBL truck = trucks.get(transportModel.getTruck());
        if(transportModel.getShipmentWeight()>truck.getMaxWeight()){
            throw new IllegalArgumentException("Truck weight limit exceeded.");
        }
        return true;
    }

    public List<String> getOrigins() {
        List<String> originAddresses = new ArrayList<>();
        for (TransportBL transport : transports.values()) {
            SiteBL origin = transport.getSource();
            if (origin != null) {
                String address = origin.getAddress();
                if (!originAddresses.contains(address)) {
                    originAddresses.add(address);
                }
            }
        }
        return originAddresses;
    }

    public List<TransportModel> getShipments(int id) {
        List<TransportModel> shipments = new ArrayList<>();
        for (Map.Entry<Integer, TransportBL> entry : transports.entrySet()) {
            TransportBL transport = entry.getValue();
            if (transport.getDriverName().equals(workers.get(id).getName())) {
                SiteBL source = transport.getSource();
                List<TransportDocumentModel> destinations = makeTransportDocumentModels(transport.getDestinations());
                shipments.add(new TransportModel(
                        transport.getDateTime(),
                        transport.getTruck(),
                        transport.getDriverName(),
                        new SiteModel(source.getAddress(), source.getPhoneNumber(), source.getContactPerson()),
                        destinations
                ));
            }
        }
        return shipments;
    }

    public List<TransportDocumentModel> makeTransportDocumentModels(List<TransportDocumentBL> transportDocuments) {
        List<TransportDocumentModel> transportDocumentModels = new ArrayList<>();
        for (TransportDocumentBL document : transportDocuments) {
            SiteModel destination = new SiteModel(document.getDestination().getAddress(), document.getDestination().getPhoneNumber(), document.getDestination().getContactPerson());
            Map<ItemModel, Integer> items = new HashMap<>();
            for (Map.Entry<ItemBL, Integer> entry : document.getItems().entrySet()) {
                items.put(new ItemModel(entry.getKey().getName(), entry.getKey().getWeight()), entry.getValue());
            }
            transportDocumentModels.add(new TransportDocumentModel(items, destination));
        }
        return transportDocumentModels;
    }

    public void removeItemFromShipment(TransportModel transportModel, String address, String itemName, int quantity) {
        SiteBL sitebl = sites.get(address);
        if (sitebl == null) {
            throw new IllegalArgumentException("Site not found.");
        }
        transportModel.removeItem(sitebl, itemName, quantity);
    }

    public boolean isTruckAvailable(String licensePlate, LocalDateTime dateTime) {
        TruckBL truck = trucks.get(licensePlate);
        if (truck == null) {
            throw new IllegalArgumentException("Truck not found.");
        }
        for (TransportBL transport : transports.values()) {
            if (transport.getTruck().equals(licensePlate) && transport.getDateTime().toLocalDate().equals(dateTime.toLocalDate())) {
                return false;
            }
        }
        if (dateTime.toLocalDate().isBefore(LocalDateTime.now().toLocalDate())) {
            return false;
        }
        return true;
    }


    public TruckModel getTruck(String truckPlate) {
        TruckBL truck = trucks.get(truckPlate);
        if (truck == null) {
            throw new IllegalArgumentException("Truck not found.");
        }
        return new TruckModel(truck.getTruckLicenseTypes(), truck.getMaxWeight(), truck.getModel(),  truck.getLicenseNumber());
    }

    public boolean canDriveTruck(int driverID, String truckLicensePlate) {
        DriverBL driver = (DriverBL) workers.get(driverID);
        TruckBL truck = trucks.get(truckLicensePlate);
        if (driver == null) {
            throw new IllegalArgumentException("Driver not found.");
        }
        if (truck == null) {
            throw new IllegalArgumentException("Truck not found.");
        }
        return driver.canDrive(truck);
    }

    public List<String> getAvailableTrucks(LocalDateTime dateTime, int weight) {
        List<String> availableTrucks = new ArrayList<>();
        for (TruckBL truck : trucks.values()) {
            if(truck.getMaxWeight() >= weight && isTruckAvailable(truck.getLicenseNumber(), dateTime)) {
                availableTrucks.add(truck.getLicenseNumber());
            }
        }
        return availableTrucks;
    }

    public List<String> getAllSites() {
        List<String> allSites = new ArrayList<>();
        for (SiteBL site : sites.values()) {
            allSites.add(site.getAddress());
        }
        return allSites;
    }
}
