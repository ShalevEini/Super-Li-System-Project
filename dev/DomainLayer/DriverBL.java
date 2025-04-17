package DomainLayer;

public class DriverBL {
    private String name;
    private String licenseType;

    public DriverBL(String name, String licenseType) {
        this.name = name;
        this.licenseType = licenseType;
    }

    public boolean canDriveTruck(TruckBL truck) {
        return this.licenseType.equals(truck.getRequiredLicenseType());
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLicenseType() {
        return licenseType;
    }
}