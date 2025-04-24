package DomainLayer;

public class TruckBL {
    private int truckID;
    private String licensePlate;
    private String model;
    private double netWeight;
    private double maxWeight;
    private String requiredLicenseType;

    public TruckBL(int truckID, String licensePlate, String model, double netWeight, double maxWeight, String requiredLicenseType) {
        this.truckID = truckID;
        this.licensePlate = licensePlate;
        this.model = model;
        this.netWeight = netWeight;
        this.maxWeight = maxWeight;
        this.requiredLicenseType = requiredLicenseType;
    }

    // Getters

    public int getTruckID() {
        return truckID;
    }
    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public double getNetWeight() {
        return netWeight;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public String getRequiredLicenseType() {
        return requiredLicenseType;
    }



}