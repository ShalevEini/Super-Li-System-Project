package PresentationLayer;

import Service.TruckSL;

public class TruckModel {
    private String licenseNumber;
    private String model;
    private double netWeight;
    private double maxWeight;

    public TruckModel(TruckSL truck) {
        this.licenseNumber = truck.getLicenseNumber();
        this.model = truck.getModel();
        this.netWeight = truck.getNetWeight();
        this.maxWeight = truck.getMaxWeight();
    }

    public String toString() {
        return model + " - " + licenseNumber + " (" + netWeight + "/" + maxWeight + " kg)";
    }
}
