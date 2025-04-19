package Service;

public class TruckSL {
    private int truckID;
    private int licensePlate;
    private String model;
    private int netWeight;
    private int maxWeight;
    private String requiredLicenseType;

    // Getters, setters, constructor(s)
    // Getters
    public int getTruckID() {
        return truckID;
    }

    public int getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public int getNetWeight() {
        return netWeight;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public String getRequiredLicenseType() {
        return requiredLicenseType;
    }

    // Setters
    public void setTruckID(int truckID) {
        this.truckID = truckID;
    }

    public void setLicensePlate(int licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setNetWeight(int netWeight) {
        this.netWeight = netWeight;
    }

    public void setMaxWeight(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void setRequiredLicenseType(String requiredLicenseType) {
        this.requiredLicenseType = requiredLicenseType;
    }
}