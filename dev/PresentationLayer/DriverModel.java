package PresentationLayer;

public class DriverModel {
    private String name;
    private String licenseType;

    public DriverModel(String name, String licenseType) {
        this.name = name;
        this.licenseType = licenseType;
    }

    public String getName() {
        return name;
    }

    public String getLicenseType() {
        return licenseType;
    }

    public String toString() {
        return "Driver [Name: " + name + ", License Type: " + licenseType + "]";
    }
}