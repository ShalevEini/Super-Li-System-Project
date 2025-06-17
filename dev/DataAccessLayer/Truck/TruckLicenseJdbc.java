package DataAccessLayer.Truck;

import DTO.TruckLicenceDTO;
import General.LicenseType;

import java.util.List;

public interface TruckLicenseJdbc {
    public void addLicense(LicenseType type, String truck) throws Exception;
    public void deleteLicensesByTruck(String truck) throws Exception;
    public List<TruckLicenceDTO> getLicensesByTruck(String truck) throws Exception;
    public void deleteAllLicenses() throws Exception;
}
