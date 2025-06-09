package DataAccessLayer.WorkerDAOMoudle;

import DTO.LicenceWorkerDTO;

import java.util.List;

public interface WorkerLicenseJdbc {
    public void addLicense(LicenceWorkerDTO license) throws Exception;
    public void deleteLicensesByWorkerId(String workerId) throws Exception;
    public List<LicenceWorkerDTO> getAllLicenses() throws Exception;
    public List<LicenceWorkerDTO> getLicensesByWorkerId(String workerId) throws Exception;
    public void deleteAllLicenses() throws Exception;
}
