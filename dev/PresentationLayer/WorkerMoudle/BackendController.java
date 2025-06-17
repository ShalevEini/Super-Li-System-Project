package PresentationLayer.WorkerMoudle;

import DomainLayer.Shift.ShiftBL;
import General.LicenseType;
import Service.ServiceFactory;
import Service.WorkerMoudle.*;

import java.util.*;

public class BackendController {
     private ServiceFactory serviceFactory;
    private static BackendController instance;
    private BackendController(ServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }
    public void LoadData(){
        serviceFactory.LoadData();
    }
    public AuthorityModel getAuthority(AuthoritySL authority){
        switch (authority) {
            case HR :
                return  AuthorityModel.HR;
            case ShiftManager:
                return AuthorityModel.ShiftManager;
            case Driver:
                return AuthorityModel.Driver;
            case ShipmentManager:
                return AuthorityModel.ShipmentManager;
            case DriverAndShiftManager:
                return AuthorityModel.DriverAndShiftManager;
            default:
                return  AuthorityModel.Worker;
        }
    }
    public static synchronized BackendController getInstance() {
        if (instance == null) {
            instance = new BackendController(ServiceFactory.getInstance());
        }
        return instance;
    }
    public WorkerModel addWorker(String id, String name, String branch, String bank_Name, String bank_Branch,
                                 String bank_Number, double salary, String terms_of_employment, List<String> roles, String password, List<LicenseType> list){
        Result<WorkerSL> result=serviceFactory.getWorkerService().addWorker(id, name, branch, bank_Name, bank_Branch, bank_Number, salary,
                terms_of_employment, roles, password,list);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new WorkerModel(result.getData());
    }
    public WorkerModel removeWorker(String id) {
        Result<WorkerSL> result=serviceFactory.getWorkerService().removeWorker(id);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new WorkerModel(result.getData());
    }
    public List<WorkerModel> seeWorkersDetails() {
        Result<List<WorkerSL>> result=serviceFactory.getWorkerService().seeWorkersDetails();

        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }

        List<WorkerModel> workers =new ArrayList<>();
        for (WorkerSL worker : result.getData()) {
            workers.add(new WorkerModel(worker));
        }
        return workers;
    }
    public AuthorityModel login(String id,String password){
        Result<AuthoritySL> result=serviceFactory.getWorkerService().login(id, password);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return (getAuthority(result.getData()));
    }
    public WorkerModel logout(String id){
        Result<WorkerSL> result=serviceFactory.getWorkerService().logout(id);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new WorkerModel(result.getData());
    }
    public WorkerModel addWorkerRole(String role, String workerID,List<LicenseType> licenseTypeList){
        Result<WorkerSL> result=serviceFactory.getWorkerService().addWorkerRole(role, workerID,licenseTypeList);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new WorkerModel(result.getData());
    }
    public RoleModel addRole(String role){
        Result<RoleSL> result=serviceFactory.getWorkerService().addRole(role);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new RoleModel(result.getData());
    }
    public BranchModel addBranch(String name, String Address){
        Result<BranchSL> result=serviceFactory.getWorkerService().addBranch(name,Address);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new BranchModel(result.getData());
    }
    public ShiftModel addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed, double HowMuchTimeTheShift) {
        Result<ShiftSL> result = serviceFactory.getShiftService().addShift(date, whichShift, branch, howMuchWorkerYouNeed,HowMuchTimeTheShift);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return new ShiftModel(result.getData());    
    }
    public WorkerModel addInlay(Date date, ShiftBL.shiftType whichShift,String id) {
        Result<WorkerSL> result = serviceFactory.getShiftService().addInlay(date, whichShift, id);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return new WorkerModel(result.getData());
    }
    public ShiftModel deleteShift(Date date, ShiftBL.shiftType whichShift, String branch) {
        Result<ShiftSL> result = serviceFactory.getShiftService().deleteShift(date, whichShift, branch);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return new ShiftModel(result.getData());
    }
    public List<WorkerModel> SwitchWorker(Date date1, ShiftBL.shiftType whichShift1, String branch1,Date date2, ShiftBL.shiftType whichShift2, String branch2,String id1,String id2) {
        Result<List<WorkerSL>> result = serviceFactory.getShiftService().SwitchWorker(date1, whichShift1, branch1, date2, whichShift2, branch2, id1, id2);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        List<WorkerModel> workerModels = new LinkedList<>();
        for(WorkerSL workerSL: result.getData()){
            workerModels.add(new WorkerModel(workerSL));
        }
        return workerModels;
    }
    public WorkerModel removeWorkerFromShift(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        Result<WorkerSL> result = serviceFactory.getShiftService().removeWorkerFromShift(date, whichShift, branch, id);
        if (result.getErrorMessage() != null)
            throw new RuntimeException(result.getErrorMessage());
        return new WorkerModel(result.getData());
    }
    public WorkerModel removeWorkerFromShiftTrytoAssignWorker(Date date, ShiftBL.shiftType whichShift, String branch,String id) {
        Result<WorkerSL> result = serviceFactory.getShiftService().removeWorkerFromShiftTrytoAssignWorker(date, whichShift, branch, id);
        if (result.getErrorMessage() != null)
            throw new RuntimeException(result.getErrorMessage());
        return new WorkerModel(result.getData());
    }
    public List<String> getAllTheRoles(){
        Result<List<String>> result=serviceFactory.getWorkerService().getAllTheRoles();
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return  result.getData();
    }
    public List<String> getAllTheWorkersRoles(String id){
        Result<List<String>> result=serviceFactory.getWorkerService().getTheWorkerRoles(id);
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return  result.getData();
    }
    public BranchModel getWorkerBranch(String id){
        Result<BranchSL> result = serviceFactory.getWorkerService().getWorkerBranch(id);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return new BranchModel(result.getData());
    }
    public Result<WorkerModel> tryToAssignWorkerToShift(String id, String role, Date date, ShiftBL.shiftType type, String branch){
        Result<WorkerSL> result = serviceFactory.getShiftService().tryToAssignWorkerToShift(id, role, date, type, branch);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return new Result<>(new WorkerModel(result.getData()));
    }
    public boolean isShiftMeetingCriteria(Date date, ShiftBL.shiftType type, String branch){
        Result<Boolean> result = serviceFactory.getShiftService().isShiftMeetingCriteria(date, type, branch);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result.getData();
    }
    public boolean deleteWorkersOfShift(Date date, ShiftBL.shiftType type, String branch){
        Result<Boolean> result = serviceFactory.getShiftService().deleteWorkersOfShift(date, type, branch);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result.getData();
    }
    public boolean didWorkerAddInlay(String id, Date date, String branch , ShiftBL.shiftType type){
        Result<Boolean> result = serviceFactory.getShiftService().didWorkerAddInlay(id, date, branch, type);
        if(result.getErrorMessage()!=null)
            throw new RuntimeException(result.getErrorMessage());
        return result.getData();
    }
    public ShiftModel ViewShift(String id, Date date,ShiftBL.shiftType type) {
        Result<ShiftSL> result = serviceFactory.getShiftService().ViewShift(id, date, type);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new ShiftModel(result.getData());

    }
    public ShiftModel ViewShiftHR(Date date,ShiftBL.shiftType type,String branch) {
        Result<ShiftSL> result = serviceFactory.getShiftService().ViewShiftHR(date, type,branch);
        if(result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new ShiftModel(result.getData());

    }
    public int howMuchFromThisRole(String role){
        Result<Integer> much=serviceFactory.getWorkerService().howMuchFromThisRole(role);
        if(much.getErrorMessage()!=null){
            throw new RuntimeException(much.getErrorMessage());
        }
        return much.getData();
    }

    public void CreateData(){
        serviceFactory.CreateData();
    }
    public void submit(Date date,ShiftBL.shiftType type,String branch){
        Result<Boolean> result=serviceFactory.getShiftService().submit(date,type,branch);
        if(result.getErrorMessage()!=null) {
            System.out.println(result.getErrorMessage());
        }
    }
    public boolean isSubmit(Date date,ShiftBL.shiftType type,String branch){
        Result<Boolean> result=serviceFactory.getShiftService().isSubmit(branch,date,type);
        if(result.getErrorMessage()!=null) {
            System.out.println(result.getErrorMessage());
        }
        return result.getData();
    }
    public List<WorkerModel> getAllthePosibleWorker(String branch, Date date, ShiftBL.shiftType shiftType){
        Result<List<WorkerSL>> result=serviceFactory.getShiftService().getAllthePosibleWorker(branch,date,shiftType);
        if (result.getErrorMessage()!=null){
            throw  new RuntimeException(result.getErrorMessage());
        }
        List<WorkerModel> workers =new ArrayList<>();
        for (WorkerSL worker : result.getData()) {
            workers.add(new WorkerModel(worker));
        }
        return workers;
    }

    public List<WorkerModel> getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(String branch, Date date, ShiftBL.shiftType shiftType){
        Result<List<WorkerSL>> result=serviceFactory.getShiftService().getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(branch,date,shiftType);
        if (result.getErrorMessage()!=null){
            throw  new RuntimeException(result.getErrorMessage());
        }
        List<WorkerModel> workers =new ArrayList<>();
        for (WorkerSL worker : result.getData()) {
            workers.add(new WorkerModel(worker));
        }
        return workers;
    }
    public  boolean isThereIsStoreKeeper(String branch,Date date,ShiftBL.shiftType type) {
        Result<Boolean> result = serviceFactory.getShiftService().isThereIsStoreKeeper(branch, date, type);
        if (result.getErrorMessage() != null) {
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getData();
    }
    public String getBranchAddress(String address){
        return serviceFactory.getWorkerService().getTheBranch(address);
    }
    public boolean oneOfTheBranches(List<String> branches,String id){
        Result<Boolean> result = serviceFactory.getWorkerService().oneOfTheBranches(branches,id);
        if (result.getErrorMessage() != null) {
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getData();
    }
    public List<WorkerModel> getAllDriver(){
        Result<List<WorkerSL>> result=serviceFactory.getWorkerService().getAllWorkerDrivers();
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<WorkerModel> workerModels=new ArrayList<>();
        for (WorkerSL workerSL:result.getData()){
            workerModels.add(new WorkerModel(workerSL));
        }
        return workerModels;
    }
    public boolean isDriver(String id){
        return serviceFactory.getWorkerService().isDriver(id);
    }
    public  Map<BranchModel,List<ShiftModel>> getAllShifts(){
        Result<Map<BranchSL,List<ShiftSL>>> result= serviceFactory.getShiftService().getAllShiftsAsMap();
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        Map<BranchModel,List<ShiftModel>> shiftModels=new HashMap<>();
        for(Map.Entry<BranchSL,List<ShiftSL>> entry:result.getData().entrySet()){
            List<ShiftModel> shifts=new ArrayList<>();
            for(ShiftSL shiftSL:entry.getValue()){
                shifts.add(new ShiftModel(shiftSL));

            }
            shiftModels.put(new BranchModel(entry.getKey()),shifts);
        }
        return shiftModels;
    }
    public List<RoleModel> getAllRoles(){
        Result<List<RoleSL>> result=serviceFactory.getWorkerService().getRoles();
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<RoleModel> roles=new ArrayList<>();
        for (RoleSL roleSL:result.getData()){
            roles.add(new RoleModel(roleSL));

        }
        return roles;
    }
    public List<BranchModel> getAllBranches(){
        Result<List<BranchSL>> result=serviceFactory.getWorkerService().getBranches();
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        List<BranchModel> branches=new ArrayList<>();
        for (BranchSL branchSL:result.getData()){
            branches.add(new BranchModel(branchSL));
        }
        return branches;
    }

    public BranchModel DeleteBranch(String branch){
        Result<BranchSL> result=serviceFactory.getWorkerService().DeleteBranch(branch);
        if (result.getErrorMessage()!=null){
            throw new RuntimeException(result.getErrorMessage());
        }
        return new BranchModel(result.getData());
    }
    //////transportModel
}
