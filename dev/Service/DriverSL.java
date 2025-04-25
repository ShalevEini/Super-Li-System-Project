package Service;

import DomainLayer.WorkersBL.DriverBL;

public class DriverSL {
    private String id;
    private String name;
    private String licenseType;

    public DriverSL(DriverBL driver) {
        this.id = driver.getId();
        this.name = driver.getName();
        this.licenseType = driver.getLicenseType();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLicenseType() {
        return licenseType;
    }
}
