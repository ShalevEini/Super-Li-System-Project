package PresentationLayer;

public class TruckModel {
    private String licensePlate;
    private String model;
    private double netWeight;
    private double maxWeight;

    public TruckModel(String licensePlate, String model, double netWeight, double maxWeight) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.netWeight = netWeight;
        this.maxWeight = maxWeight;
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

    public String toString() {
        return "Truck [License Plate: " + licensePlate + ", Model: " + model +
                ", Net Weight: " + netWeight + ", Max Weight: " + maxWeight + "]";
    }
}