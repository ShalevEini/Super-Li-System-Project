package PresentationLayer;

import DomainLayer.*;
import java.time.LocalDateTime;
import java.util.*;

public class TransportController {
    private Map<String, TruckBL> trucks;
    private Map<String, DriverBL> drivers;
    private Map<String, SiteBL> sites;
    private List<TransportBL> transports;
    private int nextTransportId;

    public TransportController() {
        trucks = new HashMap<>();
        drivers = new HashMap<>();
        sites = new HashMap<>();
        transports = new ArrayList<>();
        nextTransportId = 1;
        initializeData();
    }

    private void initializeData() {
        // Initialize sample data
        addTruck("123-45-678", "Volvo FH", 7500, 24000, "C");
        addTruck("234-56-789", "Scania R450", 8000, 26000, "C+E");

        addDriver("John Doe", "C");
        addDriver("Jane Smith", "C+E");

        addSite("Tel Aviv Port", 31234567, "Yossi Cohen");
        addSite("Haifa Port", 41234567, "David Levi");
    }

    public void addTruck(String licensePlate, String model, double netWeight, double maxWeight, String requiredLicenseType) {
        TruckBL truck = new TruckBL(trucks.size() + 1, licensePlate, model, netWeight, maxWeight, requiredLicenseType);
        trucks.put(licensePlate, truck);
    }

    public void addDriver(String name, String licenseType) {
        DriverBL driver = new DriverBL(name, licenseType);
        drivers.put(name, driver);
    }

    public void addSite(String address, int phone, String contact) {
        SiteBL site = new SiteBL(address, phone, contact);
        sites.put(address, site);
    }

    public int createTransport(LocalDateTime departureTime, String truckLicense,
                               String driverName, String sourceAddress,
                               List<String> destinationAddresses, String shippingZone) {
        TruckBL truck = trucks.get(truckLicense);
        DriverBL driver = drivers.get(driverName);
        SiteBL source = sites.get(sourceAddress);
        List<SiteBL> destinations = new ArrayList<>();

        for (String address : destinationAddresses) {
            SiteBL destination = sites.get(address);
            if (destination != null) {
                destinations.add(destination);
            }
        }

        TransportBL transport = new TransportBL(nextTransportId, departureTime, truck,
                driver, source, destinations, shippingZone);
        transports.add(transport);
        return nextTransportId++;
    }

    public void setTransportWeight(int transportId, double weight) {
        TransportBL transport = getTransport(transportId);
        if (transport != null) {
            transport.setActualWeight(weight);
        }
    }

    public TransportBL getTransport(int id) {
        for (TransportBL transport : transports) {
            if (transport.getTransportId() == id) {
                return transport;
            }
        }
        return null;
    }

    public List<TransportBL> getAllTransports() {
        return new ArrayList<>(transports);
    }

    // Getters for testing
    public Map<String, TruckBL> getTrucks() {
        return new HashMap<>(trucks);
    }

    public Map<String, DriverBL> getDrivers() {
        return new HashMap<>(drivers);
    }

    public Map<String, SiteBL> getSites() {
        return new HashMap<>(sites);
    }
}