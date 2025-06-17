package DomainLayer;

import DTO.*;
import DataAccessLayer.Branch.BranchDAL;
import DataAccessLayer.Branch.JdbcBranch;
import DataAccessLayer.Item.ItemDAL;
import DataAccessLayer.Item.JdbcItem;
import DataAccessLayer.Role.JdbcRole;
import DataAccessLayer.Role.RoleDAL;
import DataAccessLayer.Shift.JdbcShift;
import DataAccessLayer.Shift.ShiftDAL;
import DataAccessLayer.Site.JdbcSite;
import DataAccessLayer.Site.SiteDAL;
import DataAccessLayer.Transport.DocumentItemDAL;
import DataAccessLayer.Transport.JdbcDocumentItem;
import DataAccessLayer.Transport.JdbcTransport;
import DataAccessLayer.Transport.TransportDAL;
import DataAccessLayer.Truck.TruckDAL;
import DataAccessLayer.Truck.TruckJdbc;
import DataAccessLayer.Truck.TruckLicenseDAL;
import DataAccessLayer.Truck.TruckLicenseJdbc;
import DataAccessLayer.WorkerDAOMoudle.WorkerDAL;
import DataAccessLayer.WorkerDAOMoudle.WorkerJdbc;
import DataAccessLayer.WorkerDAOMoudle.WorkerLicenseDAL;
import DataAccessLayer.WorkerDAOMoudle.WorkerLicenseJdbc;
import DomainLayer.Shift.ShiftBL;
import General.LicenseType;

import java.time.LocalDateTime;
import java.util.List;

public class RepositoryImp  implements Repository{
    private final JdbcBranch branchDAL;
    private final JdbcItem itemDAL;
    private final JdbcRole roleDAL;
    private final JdbcShift shiftDAL;
    private final JdbcSite siteDAL;
    private final JdbcTransport transportDAL;
    private final JdbcDocumentItem documentItemDAL;
    private final WorkerJdbc workerDAL;
    private final WorkerLicenseJdbc workerLicenseDAL;
    private final TruckJdbc truckDAL;
    private final TruckLicenseJdbc truckLicenseDAL;
    private static RepositoryImp instance = null;

    private  RepositoryImp(){
        branchDAL = new BranchDAL();
        itemDAL = new ItemDAL();
        roleDAL = new RoleDAL();
        shiftDAL = new ShiftDAL();
        siteDAL = new SiteDAL();
        transportDAL = new TransportDAL();
        documentItemDAL = new DocumentItemDAL();
        workerDAL = new WorkerDAL();
        truckDAL = new TruckDAL();
        truckLicenseDAL = new TruckLicenseDAL();
        workerLicenseDAL=new WorkerLicenseDAL();
    }
    public static synchronized RepositoryImp getInstance() {
        if (instance == null) {
            instance = new RepositoryImp();
        }
        return instance;
    }
    @Override
    public void addBranch(BranchDTO branch) throws Exception {
        branchDAL.addBranch(branch);
    }

    @Override
    public List<BranchDTO> getAllBranches() {
        return branchDAL.getAllBranches();
    }

    @Override
    public void deleteAllFromTableBranch() {
        branchDAL.deleteAllFromTable();
    }

    @Override
    public void addItem(ItemDTO ItemDTO) throws Exception {
        itemDAL.addItem(ItemDTO);
    }

    @Override
    public List<ItemDTO> getAllItems() {
        return itemDAL.getAllItems();
    }

    @Override
    public void deleteItemByName(String name) throws Exception {
        itemDAL.deleteItemByName(name);
    }

    @Override
    public void deleteAllDataItem() {
        itemDAL.deleteAllData();
    }

    @Override
    public void addRole(RoleDTO role) throws Exception {
        roleDAL.addRole(role);
    }

    @Override
    public List<RoleDTO> getAllRoles() throws Exception {
        return roleDAL.getAllRoles();
    }

    @Override
    public void deleteAllFromTableRole() {
        roleDAL.deleteAllFromTable();
    }

    @Override
    public void AddPotentialWorkers(String workerId, ShiftDTO dto) throws Exception {
        shiftDAL.AddPotentialWorkers(workerId,dto);
    }

    @Override
    public void AddWorkerToShift(String workerId, ShiftDTO dto, String Role) throws Exception {
        shiftDAL.AddWorkerToShift(workerId,dto,Role);
    }

    @Override
    public void AddRoleToShift(ShiftDTO dto, String role, int howMuch) throws Exception {
        shiftDAL.AddRoleToShift(dto,role,howMuch);
    }

    @Override
    public void AddShift(ShiftDTO dto) throws Exception {
        shiftDAL.AddShift(dto);
    }

    @Override
    public void deleteWorkerFromShift(ShiftDTO dto, String workerId) throws Exception {
        shiftDAL.deleteWorkerFromShift(dto,workerId);
    }

    @Override
    public List<ShiftDTO> getAllShifts() {
        return shiftDAL.getAllShifts();
    }

    @Override
    public List<ShiftWorkerDTO> getAllWorkerShifts() {
        return shiftDAL.getAllWorkerShifts();
    }

    @Override
    public List<potentialWorkersDTO> getAllPotentialWorkers() {
        return shiftDAL.getAllPotentialWorkers();
    }

    @Override
    public List<ShiftRoleDTO> getAllRoleShifts() {
        return shiftDAL.getAllRoleShifts();
    }

    @Override
    public void deleteAllFromTableShift(String name) {
        shiftDAL.deleteAllFromTable(name);
    }

    @Override
    public void deleteShiftFromTable(String tableName, ShiftDTO dto) throws Exception {
        shiftDAL.deleteShiftFromTable(tableName,dto);
    }

    @Override
    public void addSite(SiteDTO dto) throws Exception {
        siteDAL.addSite(dto);
    }

    @Override
    public List<SiteDTO> getAllSites() {
        return siteDAL.getAllSites();
    }

    @Override
    public void deleteSite(String address) throws Exception {
        siteDAL.deleteSite(address);
    }

    @Override
    public void deleteAllDataSite() {
        siteDAL.deleteAllData();
    }

    @Override
    public void addTransport(TransportDTO dto) throws Exception {
        transportDAL.addTransport(dto);
    }

    @Override
    public void removeTransport(TransportDTO dto) throws Exception {
        transportDAL.removeTransport(dto);
    }

    @Override
    public void updateStringField(TransportDTO dto, String columnName, String newValue) throws Exception {
        transportDAL.updateStringField(dto,columnName,newValue);
    }

    @Override
    public void updateShipmentWeight(TransportDTO dto, double newWeight) throws Exception {
        transportDAL.updateShipmentWeight(dto,newWeight);
    }

    @Override
    public List<TransportDTO> getAllTransports() throws Exception {
        return transportDAL.getAllTransports();
    }

    @Override
    public void deleteAllTransports() throws Exception {
        transportDAL.deleteAllTransports();
    }

    @Override
    public void addDocumentItem(DocumentItemDTO item) throws Exception {
        documentItemDAL.addDocumentItem(item);
    }

    @Override
    public void updateDocumentItemQuantity(DocumentItemDTO item) throws Exception {
        documentItemDAL.updateDocumentItemQuantity(item);
    }

    @Override
    public void deleteDocumentItem(DocumentItemDTO item) throws Exception {
        documentItemDAL.deleteDocumentItem(item);
    }

    @Override
    public List<DocumentItemDTO> getDocumentsByTransport(LocalDateTime dateTime, ShiftBL.shiftType whichShift, String driverName, String truck) throws Exception {
        return documentItemDAL.getDocumentsByTransport(dateTime,whichShift,driverName,truck);
    }

    @Override
    public void updateDocumentItemField(DocumentItemDTO item, String columnName, String newValue) throws Exception {
        documentItemDAL.updateDocumentItemField(item,columnName,newValue);
    }

    @Override
    public void deleteAllDocumentItems() throws Exception {
        documentItemDAL.deleteAllDocumentItems();
    }

    @Override
    public void addTruckBasic(TruckDTO dto) throws Exception {
        truckDAL.addTruckBasic(dto);
    }

    @Override
    public List<TruckDTO> getAllTrucks() {
        return truckDAL.getAllTrucks();
    }

    @Override
    public void deleteTruck(String licenseNumber) throws Exception {
        truckDAL.deleteTruck(licenseNumber);
    }

    @Override
    public void deleteAllDataTruck() {
        truckDAL.deleteAllData();
    }

    @Override
    public void addLicense(LicenseType type, String truck) throws Exception {
        truckLicenseDAL.addLicense(type, truck);
    }

    @Override
    public void deleteLicensesByTruck(String truck) throws Exception {
        truckLicenseDAL.deleteLicensesByTruck(truck);
    }

    @Override
    public List<TruckLicenceDTO> getLicensesByTruck(String truck) throws Exception {
        return truckLicenseDAL.getLicensesByTruck(truck);
    }

    @Override
    public void deleteAllLicensesTruck() throws Exception {
        truckLicenseDAL.deleteAllLicenses();
    }

    @Override
    public void addWorker(WorkerDTO dto) throws Exception {
        workerDAL.addWorker(dto);
    }

    @Override
    public void addWorkerRole(String workerId, String role) throws Exception {
        workerDAL.addWorkerRole(workerId,role);
    }

    @Override
    public List<WorkerDTO> getAllWorkers() {
        return workerDAL.getAllWorkers();
    }

    @Override
    public List<WorkerRoleDTO> getAllTheWorkerRoles(String id) {
        return workerDAL.getAllTheWorkerRoles(id);
    }

    @Override
    public void updateWorkerDetail(String whichfield, String id, String newValue) {
        workerDAL.updateWorkerDetail(whichfield,id,newValue);
    }

    @Override
    public void deleteWorkerRole(String id) {
        workerDAL.deleteWorkerRole(id);
    }

    @Override
    public void deleteAllFromTable(String name) {
        workerDAL.deleteAllFromTable(name);
    }

    @Override
    public void deleteWorkerById(String workerId) {
        workerDAL.deleteWorkerById(workerId);
    }

    @Override
    public WorkerDTO getWorkerById(String id) {
        return workerDAL.getWorkerById(id);
    }

    @Override
    public void addLicense(LicenceWorkerDTO license) throws Exception {
        workerLicenseDAL.addLicense(license);
    }

    @Override
    public void deleteLicensesByWorkerId(String workerId) throws Exception {
        workerLicenseDAL.deleteLicensesByWorkerId(workerId);
    }

    @Override
    public List<LicenceWorkerDTO> getAllLicenses() throws Exception {
        return workerLicenseDAL.getAllLicenses();
    }

    @Override
    public List<LicenceWorkerDTO> getLicensesByWorkerId(String workerId) throws Exception {
        return workerLicenseDAL.getLicensesByWorkerId(workerId);
    }

    @Override
    public void deleteAllLicensesWorker() throws Exception {
        workerLicenseDAL.deleteAllLicenses();
    }
}
