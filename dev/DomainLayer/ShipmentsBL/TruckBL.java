package DomainLayer.ShipmentsBL;

import DataAccessLayer.TruckDAO;
import General.LicenseType;
import PresentationLayer.ShipmentsPL.TruckModel;

import java.util.List;

public class TruckBL {
    private String licenseNumber;
    private String model;
    private double maxWeight;
    private List<LicenseType> licensesRequired;

    public TruckBL(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
    }

    public TruckBL(TruckDAO truckDAO) {
        this.licenseNumber = truckDAO.getLicenseNumber();
        this.model = truckDAO.getModel();
        this.maxWeight = truckDAO.getMaxWeight();
        this.licensesRequired = truckDAO.getLicensesRequired();
        truckDAO.persistAfterLoad();
    }

    public TruckBL(TruckModel truck) {
        this.licenseNumber = truck.getLicensePlate();
        this.model = truck.getModel();
        this.maxWeight = truck.getMaxWeight();
        this.licensesRequired = List.copyOf(truck.getLicensesRequired());
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getModel() {
        return model;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public List<LicenseType> getTruckLicenseTypes() {
        return licensesRequired;
    }
}
