package DomainLayer.ShipmentsBL;

import General.LicenseType;

import java.util.List;

public class TruckBL {
    private final String licenseNumber;
    private final String model;
    private final double netWeight;
    private final double maxWeight;
    private final List<LicenseType> licensesRequired;

    public TruckBL(String licenseNumber, String model, double netWeight, double maxWeight, List<LicenseType> licensesRequired) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.netWeight = netWeight;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
    }

    public TruckBL(TruckBL truck) {
        this.licenseNumber = truck.getLicenseNumber();
        this.model = truck.getModel();
        this.netWeight = truck.getNetWeight();
        this.maxWeight = truck.getMaxWeight();
        this.licensesRequired = List.copyOf(truck.getTruckLicenseTypes());
    }

    public String getLicenseNumber() { return licenseNumber; }
    public String getModel() { return model; }
    public double getNetWeight() { return netWeight; }
    public double getMaxWeight() { return maxWeight; }
    public List<LicenseType> getTruckLicenseTypes() {
        return List.copyOf(licensesRequired);
    }
}
