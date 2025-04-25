package DomainLayer;

public class TruckBL {
    private String licenseNumber;
    private String model;
    private double netWeight;
    private double maxWeight;

    public TruckBL(String licenseNumber, String model, double netWeight, double maxWeight) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.netWeight = netWeight;
        this.maxWeight = maxWeight;
    }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getNetWeight() { return netWeight; }
    public void setNetWeight(double netWeight) { this.netWeight = netWeight; }

    public double getMaxWeight() { return maxWeight; }
    public void setMaxWeight(double maxWeight) { this.maxWeight = maxWeight; }
}
