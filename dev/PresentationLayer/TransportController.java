package PresentationLayer;

import java.util.ArrayList;
import java.util.List;

public class TransportController {
    private List<TruckModel> trucks = new ArrayList<>();
    private List<DriverModel> drivers = new ArrayList<>();
    private List<SiteModel> sites = new ArrayList<>();
    private List<TransportModel> transports = new ArrayList<>();

    // Truck Management
    public void addTruck(TruckModel truck) {
        trucks.add(truck);
    }

    public List<TruckModel> getTrucks() {
        return trucks;
    }

    // Driver Management
    public void addDriver(DriverModel driver) {
        drivers.add(driver);
    }

    public List<DriverModel> getDrivers() {
        return drivers;
    }

    // Site Management
    public void addSite(SiteModel site) {
        sites.add(site);
    }

    public List<SiteModel> getSites() {
        return sites;
    }

    // Transport Management
    public void scheduleTransport(TransportModel transport) {
        transports.add(transport);
    }

    public List<TransportModel> getTransports() {
        return transports;
    }
}
