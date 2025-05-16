package DomainLayer.ShipmentsBL;

import DataAccessLayer.Transport.TruckDAO;
import General.LicenseType;
import PresentationLayer.ShipmentsPL.TruckModel;

import java.util.ArrayList;
import java.util.List;

public class TruckBL {
    private String licenseNumber;
    private String model;
    private double maxWeight;
    private double truckWeight;
    private List<LicenseType> licensesRequired;
    private TruckDAO dao;


    public TruckBL(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight) {
        dao=new TruckDAO(licenseNumber,model,maxWeight,truckWeight);
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
        this.truckWeight = truckWeight;
        try {
            dao.persist(licensesRequired);
        }catch (Exception e){
            throw new RuntimeException( e.getMessage());
        }
    }

    public TruckBL(TruckDAO truckDAO) {
        this.licenseNumber = truckDAO.getLicenseNumber();
        this.model = truckDAO.getModel();
        this.maxWeight = truckDAO.getMaxWeight();
        this.truckWeight=truckDAO.getTruckWeight();
        this.licensesRequired = new ArrayList<>();
        truckDAO.persistAfterLoad();
        dao=truckDAO;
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
    public void setLicensesRequired(List<LicenseType> list){
        this.licensesRequired=list;
    }
    public double getTruckWeight() {
        return truckWeight;
    }
    @Override
    public String toString() {
        return "TruckBL {" +
                "licenseNumber='" + licenseNumber + '\'' +
                ", model='" + model + '\'' +
                ", maxWeight=" + maxWeight +
                ", truckWeight=" + truckWeight +
                ", licensesRequired=" + licensesRequired +
                '}';
    }

}
