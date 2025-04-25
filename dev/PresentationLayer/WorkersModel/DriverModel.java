package PresentationLayer.WorkersModel;

import General.LicenseType;
import General.Role;
import Service.DriverSL;

import java.util.ArrayList;
import java.util.List;

public class DriverModel extends WorkerModel {

    public List<LicenseType> licenses;

    public DriverModel(int id, String name, String address, String phoneNumber, List<LicenseType> licenses) {
        super(id, name, address, phoneNumber, Role.DRIVER);
        this.licenses = new ArrayList<>(licenses);
    }

    public DriverModel(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.DRIVER);
        this.licenses = new ArrayList<>();
    }

    public void addLicenseType(LicenseType licenseType) {
        licenses.add(licenseType);
    }

    public void removeLicenseType(LicenseType licenseType) {
        licenses.remove(licenseType);
    }

    public List<LicenseType> getLicenses() {
        return new ArrayList<>(licenses);
    }

}
