package DomainLayer.ShipmentsBL;

import General.LicenseType;
import PresentationLayer.ShipmentsPL.TruckModel;

import java.util.List;

public class TruckBL {
    private final String licenseNumber;
    private final String model;
    private final double maxWeight;
    private final List<LicenseType> licensesRequired;

    public TruckBL(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
    }

    public TruckBL(TruckModel truck) {
        this.licenseNumber = truck.getLicensePlate();
        this.model = truck.getModel();
        this.maxWeight = truck.getMaxWeight();
        this.licensesRequired = List.copyOf(truck.getLicensesRequired());
    }

    public String getLicenseNumber() { return licenseNumber; }
    public String getModel() { return model; }
    public double getMaxWeight() { return maxWeight; }
    public List<LicenseType> getTruckLicenseTypes() {
        return List.copyOf(licensesRequired);
    }
}
