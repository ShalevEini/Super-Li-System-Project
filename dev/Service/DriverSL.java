package Service;

public class DriverSL {
    private String name;
    private String licenseType;

    public DriverSL(String name, String licenseType) {
        this.name = name;
        this.licenseType = licenseType;
    }

    // Getters, setters, constructor(s)
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLicenseType() {
        return licenseType;
    }
    public void setLicenseType(String licenseType) {
        this.licenseType = licenseType;
    }

}