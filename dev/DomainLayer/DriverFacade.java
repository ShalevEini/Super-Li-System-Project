package DomainLayer;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class DriverFacade {
    private Map<String , DriverBL> drivers;

    public DriverFacade() {
        this.drivers = new Hashtable<String, DriverBL>();
    }
    public DriverBL getDriver(String driverId) {
        return drivers.get(driverId);
    }
    public void addDriver(String driverId, DriverBL driver) {
        drivers.put(driverId, driver);
    }
    public void removeDriver(String driverId) {
        drivers.remove(driverId);
    }
    public void updateDriver(String driverId, DriverBL driver) {
        drivers.put(driverId, driver);
    }
    public Map<String, DriverBL> getAllDrivers() {
        return drivers;
    }

}
