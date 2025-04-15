package DomainLayer;

public class Truck {
    private int truckID;
    private int licensePlate;
    private String model;
    private int netWeight;
    private int maxWeight;
    private String requiredLicenseType;

    // Getters, setters, constructor(s)

    public Truck(int truckID, int licensePlate, String model, int netWeight, int maxWeight, String requiredLicenseType) {
        this.truckID = truckID;
        this.licensePlate = licensePlate;
        this.model = model;
        this.netWeight = netWeight;
        this.maxWeight = maxWeight;
        this.requiredLicenseType = requiredLicenseType;
    }
}