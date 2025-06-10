package PresentationLayer.TransportMoulde;

import General.LicenseType;
import Service.TransportMoudle.TruckSL;

import java.util.List;

public class TruckModel {
    private final String licensePlate;
    private final String model;
    private final double maxWeight;
    private final List<LicenseType> licensesRequired;
    private  double truckWeight;
    public TruckModel(List<LicenseType> licensesRequired, double maxWeight,  String model, String licensePlate,double truckWeight) {
        this.licensesRequired = licensesRequired;
        this.maxWeight = maxWeight;
        this.model = model;
        this.licensePlate = licensePlate;
        this.truckWeight = truckWeight;
    }

    public TruckModel(TruckModel truck) {
        this.licensesRequired = truck.getLicensesRequired();
        this.maxWeight = truck.getMaxWeight();
        this.model = truck.getModel();
        this.licensePlate = truck.getLicensePlate();
    }
    public TruckModel(TruckSL truck) {
        this.licensesRequired = truck.getTruckLicenseTypes();
        this.maxWeight = truck.getMaxWeight();
        this.model = truck.getModel();
        this.licensePlate = truck.getLicenseNumber();
        this.truckWeight=truck.getMaxWeight();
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
    public double getTruckWeight() {
        return truckWeight;
    }
    public double getMaxWeight() {
        return maxWeight;
    }
    @Override
    public String toString() {
        return "TruckModel {" +
                "licensePlate='" + licensePlate + '\'' +
                ", model='" + model + '\'' +
                ", maxWeight=" + maxWeight +
                ", truckWeight=" + truckWeight +
                ", licensesRequired=" + licensesRequired +
                '}';
    }

}
