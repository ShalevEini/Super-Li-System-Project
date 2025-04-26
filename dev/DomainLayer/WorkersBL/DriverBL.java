package DomainLayer.WorkersBL;

import DomainLayer.ShipmentsBL.TruckBL;
import General.LicenseType;
import General.Role;
import PresentationLayer.WorkersModels.DriverModel;
import PresentationLayer.WorkersModels.WorkerModel;

import java.util.List;

public class DriverBL extends WorkerBL {
    public List<LicenseType> licenses;

    public DriverBL(int id, String name, String address, String phoneNumber, List<LicenseType> licenses) {
        super(id, name, address, phoneNumber, Role.DRIVER);
        this.licenses = licenses;
    }

   public DriverBL(DriverModel driver) {
        super(driver.getId(), driver.getName(), driver.getAddress(), driver.getPhoneNumber(), Role.DRIVER);
        this.licenses = driver.licenses;
    }

    public void update(WorkerModel driver) {
        super.update(driver);
        if(driver instanceof DriverModel) {
            DriverModel driverModel = (DriverModel) driver;
            this.licenses = driverModel.getLicenses();
        }
    }

    public List<LicenseType> getLicenses() {
        return licenses;
    }

    public boolean canDrive(TruckBL truck){
        if (truck == null) {
            throw new IllegalArgumentException("Cannot be null.");
        }
        List<LicenseType> truckLicenses = truck.getTruckLicenseTypes();
        boolean isLicenseCompatible = false;
        for (LicenseType license : getLicenses()) {
            if (truckLicenses.contains(license)) {
                isLicenseCompatible = true;
                break;
            }
        }
        return isLicenseCompatible;
    }
}
