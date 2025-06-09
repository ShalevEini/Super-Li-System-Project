package DomainLayer.Truck;

import DTO.TruckDTO;
import DomainLayer.RepositoryImp;
import General.LicenseType;
import PresentationLayer.TransportMoulde.TruckModel;

import java.util.ArrayList;
import java.util.List;

public class TruckBL {
    private String licenseNumber;
    private String model;
    private double maxWeight;
    private double truckWeight;
    private List<LicenseType> licensesRequired;
    private boolean isPersist=false;

    public TruckBL(String licenseNumber, String model, double maxWeight, List<LicenseType> licensesRequired,double truckWeight) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequired = licensesRequired;
        this.truckWeight = truckWeight;
        try {
            RepositoryImp.getInstance().addTruckBasic(new TruckDTO(licenseNumber, model, maxWeight, truckWeight));
            for(LicenseType license: licensesRequired) {
                RepositoryImp.getInstance().addLicense(license,licenseNumber);
            }
            isPersist=true;
        }catch (Exception e){
            throw new RuntimeException( e.getMessage());
        }
    }

    public TruckBL(TruckDTO truckDTO) {
        this.licenseNumber = truckDTO.licenseNumber();
        this.model = truckDTO.model();
        this.maxWeight = truckDTO.maxWeight();
        this.truckWeight=truckDTO.truckWeight();
        this.licensesRequired = new ArrayList<>();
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
