package Service.TransportService;

import DomainLayer.ShipmentsBL.TruckBL;
import General.LicenseType;
import PresentationLayer.ShipmentsPL.TruckModel;

import java.util.List;

public class TruckSL {
    private  String licenseNumber;
    private  String model;
    private  double maxWeight;
    private  double truckWeight;
    private  List<LicenseType> licensesRequired;

    public TruckSL(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
        this.truckWeight = truckWeight;
    }
    public TruckSL(TruckBL truckBL){
        this.licenseNumber=truckBL.getLicenseNumber();
        this.model=truckBL.getModel();
        this.maxWeight=truckBL.getMaxWeight();
        this.licensesRequired=truckBL.getTruckLicenseTypes();
        this.truckWeight=truckBL.getTruckWeight();
    }



    public String getLicenseNumber() { return licenseNumber; }
    public String getModel() { return model; }
    public double getMaxWeight() { return maxWeight; }
    public List<LicenseType> getTruckLicenseTypes() {
        return licensesRequired;
    }
}
