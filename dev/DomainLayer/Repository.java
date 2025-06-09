package DomainLayer;

import DTO.*;

import DomainLayer.Shift.ShiftBL;
import General.LicenseType;


import java.time.LocalDateTime;
import java.util.List;

public interface Repository {

    ///Branch
    public void addBranch(BranchDTO branch) throws Exception;
    public List<BranchDTO> getAllBranches();
    public void deleteAllFromTableBranch();

    ///Item
    public void addItem(ItemDTO ItemDTO)throws Exception;
    public List<ItemDTO> getAllItems();
    public void deleteItemByName(String name)throws Exception;
    public void deleteAllDataItem();

    ///Role
    public void addRole(RoleDTO role)throws Exception;
    public List<RoleDTO> getAllRoles() throws Exception;
    public void deleteAllFromTableRole();

    ///Shift
    public void AddPotentialWorkers(String workerId, ShiftDTO dto) throws Exception;
    public void AddWorkerToShift(String workerId, ShiftDTO dto,String Role) throws Exception;
    public void AddRoleToShift(ShiftDTO dto, String role,int howMuch) throws Exception;
    public void AddShift(ShiftDTO dto) throws Exception;
    public void deleteWorkerFromShift(ShiftDTO dto,String workerId) throws Exception;
    public List<ShiftDTO> getAllShifts();
    public List<ShiftWorkerDTO> getAllWorkerShifts();
    public List<potentialWorkersDTO> getAllPotentialWorkers();
    public List<ShiftRoleDTO> getAllRoleShifts();
    public  void deleteAllFromTableShift(String name);
    public void deleteShiftFromTable(String tableName, ShiftDTO dto) throws Exception;

    ///Site
    public void addSite(SiteDTO dto) throws Exception;
    public List<SiteDTO> getAllSites();
    public void deleteSite(String address) throws Exception;
    public void deleteAllDataSite();

    ///Transport
    public void addTransport(TransportDTO dto) throws Exception;
    public void removeTransport(TransportDTO dto) throws Exception;
    public void updateStringField(TransportDTO dto, String columnName, String newValue) throws Exception;
    public void updateShipmentWeight(TransportDTO dto, double newWeight) throws Exception;
    public List<TransportDTO> getAllTransports() throws Exception;
    public void deleteAllTransports() throws Exception;

    ///DocumentItem
    public void addDocumentItem(DocumentItemDTO item) throws Exception;
    public void updateDocumentItemQuantity(DocumentItemDTO item) throws Exception;
    public void deleteDocumentItem(DocumentItemDTO item) throws Exception;
    public List<DocumentItemDTO> getDocumentsByTransport(LocalDateTime dateTime, ShiftBL.shiftType whichShift,
                                                         String driverName, String truck) throws Exception;
    public void updateDocumentItemField(DocumentItemDTO item, String columnName, String newValue) throws Exception;
    public void deleteAllDocumentItems() throws Exception;

    ///Truck
    public void addTruckBasic(TruckDTO dto) throws Exception;
    public List<TruckDTO> getAllTrucks();
    public void deleteTruck(String licenseNumber) throws Exception;
    public void deleteAllDataTruck();

    ///Truck licence
    public void addLicense(LicenseType type, String truck) throws Exception;
    public void deleteLicensesByTruck(String truck) throws Exception;
    public List<TruckLicenceDTO> getLicensesByTruck(String truck) throws Exception;
    public void deleteAllLicensesTruck() throws Exception;

    //Worker
    public void addWorker(WorkerDTO dto) throws Exception;
    public void addWorkerRole(String workerId, String role) throws Exception;
    public List<WorkerDTO> getAllWorkers();
    public List<WorkerRoleDTO> getAllTheWorkerRoles(String id);
    public void updateWorkerDetail(String whichfield, String id, String newValue);
    public void deleteWorkerRole(String id);
    public void deleteAllFromTable(String name);
    public void deleteWorkerById(String workerId);
    public WorkerDTO getWorkerById(String id);

    ///Worker licence
    public void addLicense(LicenceWorkerDTO license) throws Exception;
    public void deleteLicensesByWorkerId(String workerId) throws Exception;
    public List<LicenceWorkerDTO> getAllLicenses() throws Exception;
    public List<LicenceWorkerDTO> getLicensesByWorkerId(String workerId) throws Exception;
    public void deleteAllLicensesWorker() throws Exception;

}
