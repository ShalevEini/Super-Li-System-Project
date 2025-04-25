package DomainLayer;

public class DriverBL {
    private String id;
    private String name;
    private String licenseType;

    public DriverBL(String id, String name, String licenseType) {
        this.id = id;
        this.name = name;
        this.licenseType = licenseType;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLicenseType() { return licenseType; }
    public void setLicenseType(String licenseType) { this.licenseType = licenseType; }
}
