package PresentationLayer.ShipmentsPL;

import General.LicenseType;
import Service.TruckSL;

import java.util.List;

public class TruckModel {
    private final String licensePlate;
    private final String model;
    private final double netWeight;
    private final double maxWeight;
    private final List<LicenseType> licensesRequired;

    public TruckModel(List<LicenseType> licensesRequired, double maxWeight, double netWeight, String model, String licensePlate) {
        this.licensesRequired = licensesRequired;
        this.maxWeight = maxWeight;
        this.netWeight = netWeight;
        this.model = model;
        this.licensePlate = licensePlate;
    }

    public TruckModel(TruckModel truck) {
        this.licensesRequired = truck.getLicensesRequired();
        this.maxWeight = truck.getMaxWeight();
        this.netWeight = truck.getNetWeight();
        this.model = truck.getModel();
        this.licensePlate = truck.getLicensePlate();
    }


    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public List<LicenseType> getLicensesRequired() {
        return List.copyOf(licensesRequired);
    }

    public double getNetWeight() {
        return netWeight;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public String toString() {
        return model + " - " + licensePlate + " (" + netWeight + "/" + maxWeight + " kg)";
    }
}
