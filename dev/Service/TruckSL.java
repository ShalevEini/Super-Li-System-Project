package Service;

import DomainLayer.ShipmentsBL.TruckBL;

public class TruckSL {
    private String licenseNumber;
    private String model;
    private double netWeight;
    private double maxWeight;

    public TruckSL(TruckBL truck) {
        this.licenseNumber = truck.getLicenseNumber();
        this.model = truck.getModel();
        this.netWeight = truck.getNetWeight();
        this.maxWeight = truck.getMaxWeight();
    }

    public String getLicenseNumber() {
        return licenseNumber;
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
}
