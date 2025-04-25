package PresentationLayer;

import Service.DriverSL;

public class DriverModel {
    private String id;
    private String name;
    private String licenseType;

    public DriverModel(DriverSL driver) {
        this.id = driver.getId();
        this.name = driver.getName();
        this.licenseType = driver.getLicenseType();
    }

    public String toString() {
        return name + " (" + licenseType + ")";
    }
}
