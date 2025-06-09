package Service.WorkerMoudle;

import DomainLayer.Branch.BranchBL;
import DomainLayer.Branch.BranchFacade;
import DomainLayer.Role.RoleBL;
import DomainLayer.Role.RoleFacade;
import DomainLayer.Worker.Authority;
import DomainLayer.Worker.Worker;
import DomainLayer.Worker.WorkerFacade;
import General.LicenseType;

import java.util.ArrayList;
import java.util.List;

public class WorkerService {
    private WorkerFacade workerFacade;
    private RoleFacade roleFacade;
    private BranchFacade branchFacade;
    public WorkerService(WorkerFacade workerFacade) {
        this.workerFacade=workerFacade;
        this.roleFacade=workerFacade.getRoleFacade();
        this.branchFacade=workerFacade.getBranchFacade();
    }
     public Result<WorkerSL> addWorker(String id, String name, String branch, String bank_Name, String bank_Branch,
                                       String bank_Number, double salary, String terms_of_employment, List<String> roles, String password, List<LicenseType> list) {
        try {
            Worker WorkerBL=workerFacade.addWorker(id,name,branch,bank_Name,bank_Branch,bank_Number,salary,terms_of_employment,roles,password);
            WorkerSL WorkerSL=new WorkerSL(WorkerBL);
            if(!list.isEmpty()){
                workerFacade.addLicence(list,id);
            }
            return new Result<>(WorkerSL);
        }catch (Exception e){
            Result<WorkerSL> result=new Result<>(e.getMessage());
            return result;
        }
     }
     public Result<WorkerSL> removeWorker(String id) {
        try {
            Worker WorkerBL=workerFacade.removeWorker(id);
            WorkerSL WorkerSL=new WorkerSL(WorkerBL);
            return new Result<>(WorkerSL);
        }catch (Exception e){
            Result<WorkerSL> result=new Result<>(e.getMessage());
            return result;
        }
     }
    public Result<Integer> howMuchFromThisRole(String role){
        try {
            Integer In=workerFacade.howMuchFromThisRole(role);
            return new Result<Integer>(In);
        }catch (Exception e){
            Result<Integer> result=new Result<>(e.getMessage());
            return result;
        }
    }
     public Result<List<WorkerSL>> seeWorkersDetails() {
        try {
            List<Worker> ListWorkerBL=workerFacade.seeWorkersDetails();
            List<WorkerSL> ListWorkerSL=new ArrayList<>();
            for(Worker WorkerBL:ListWorkerBL){
                ListWorkerSL.add(new WorkerSL(WorkerBL));
            }
            return new Result<>(ListWorkerSL);
        }catch (Exception e){
            Result<List<WorkerSL>> result=new Result<>(e.getMessage());
            return result;
        }
     }
    public Result<AuthoritySL> login(String id, String password){
        try {
            Authority authority=workerFacade.login(id, password);
            AuthoritySL authoritySL=getAuthority(authority);
            return new Result<>(authoritySL);
        }catch (Exception e){
            Result<AuthoritySL> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<WorkerSL> logout(String id){
        try {
            Worker WorkerBL=workerFacade.logout(id);
            WorkerSL WorkerSL=new WorkerSL(WorkerBL);
            return new Result<>(WorkerSL);
        }catch (Exception e){
            Result<WorkerSL> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<WorkerSL> addWorkerRole(String role, String workerID,List<LicenseType> list){
        try {
            Worker WorkerBL=workerFacade.addWorkerRole(role,workerID);
            WorkerSL WorkerSL=new WorkerSL(WorkerBL);
            if(!list.isEmpty()){
                workerFacade.addLicence(list,workerID);
            }
            return new Result<>(WorkerSL);
        }catch (Exception e){
            Result<WorkerSL> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<RoleSL> addRole(String role){
        try {
            RoleBL RoleBL =roleFacade.addRole(role);
            RoleSL RoleSL=new RoleSL(RoleBL);
            return new Result<>(RoleSL);

        }catch (Exception e){
            Result<RoleSL> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<BranchSL> addBranch(String name, String Address){
        try {
            BranchBL BranchBL=branchFacade.addBranch(name, Address);
            BranchSL BranchSL=new BranchSL(BranchBL);
            return new Result<>(BranchSL);
        }catch (Exception e){
            Result<BranchSL> result=new Result<>(e.getMessage());
            return result;

        }
    }
    public AuthoritySL getAuthority(Authority authority){
        switch (authority) {
            case HR :
                return  AuthoritySL.HR;
            case ShiftManager:
                return AuthoritySL.ShiftManager;
            case ShipmentManager:
                return AuthoritySL.ShipmentManager;
            case DriverAndShiftManager:
                return AuthoritySL.DriverAndShiftManager;
            case Driver:
                return AuthoritySL.Driver;
            default:
                return  AuthoritySL.Worker;
        }
    }
    public Result<List<String>> getAllTheRoles(){
        try{
            List<String> roles=roleFacade.getAllTheRoles();
            Result<List<String>> list=new Result<>(roles);
            return list;
        }catch (Exception e){
            Result<List<String>> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public String getTheBranch(String Address){
        return branchFacade.getBranchByAddress(Address);
    }
    public Result<List<String>> getTheWorkerRoles(String id){
        try{
            List<String> roles=workerFacade.getTheWorkerRoles(id);
            Result<List<String>> list=new Result<>(roles);
            return list;
        }catch (Exception e){
            Result<List<String>> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<Boolean> oneOfTheBranches(List<String> branches,String id){
        try{
            Boolean isB=workerFacade.oneOfTheBranches(branches,id);
            Result<Boolean> l=new Result<>(isB);
            return l;
        }catch (Exception e){
            Result<Boolean> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public Result<BranchSL> getWorkerBranch(String id){
        try{
            BranchBL branch = workerFacade.getBranch(id);
            Result<BranchSL> result = new Result<>(new BranchSL(branch));
            return result;
        } catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<List<WorkerSL>> getAllWorkerDrivers(){
        try {
            List<Worker> workers = workerFacade.getAllTheDriver();
            List<WorkerSL> workerSLs = new ArrayList<>();
            for (Worker worker : workers) {
                workerSLs.add(new WorkerSL(worker));
            }
            Result<List<WorkerSL>> result=new Result<>(workerSLs);
            return result;
        }catch (Exception e){
            Result<List<WorkerSL>> result=new Result<>(e.getMessage());
            return result;
        }
    }
    public void CreateExapmle(){
        try {
            workerFacade.CreateExapmle();
        }catch (Exception e){

        }
    }
    public void LoadDefultData(){
        try {
            workerFacade.LoadDefultData();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void LoadDefult(){
        try {
            workerFacade.LoadDefult();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void LoadData(){
        try {
            workerFacade.LoadData();
        }catch (Exception e){

        }
    }
    public boolean isDriver(String id){
        try {
            return workerFacade.isDriver(id);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public Result<List<BranchSL>> getBranches(){
        try {
            List<BranchBL> branchBLS=branchFacade.getBranch();
            List<BranchSL> branchSLs = new ArrayList<>();
            for (BranchBL branchBL : branchBLS) {
                branchSLs.add(new BranchSL(branchBL));
            }
            Result<List<BranchSL>> result=new Result<>(branchSLs);
            return result;
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<List<RoleSL>> getRoles(){
        try {
            List<RoleBL> roleBLS=roleFacade.getAllRoles();
            List<RoleSL> roleSLs = new ArrayList<>();
            for (RoleBL roleBL : roleBLS) {
                roleSLs.add(new RoleSL(roleBL));
            }
            Result<List<RoleSL>> result=new Result<>(roleSLs);
            return result;
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
//    public Result<RoleSL> DeleteRole(String role){
//        try {
////            RoleBL roleBL=roleFacade.DeleteRole(role);
//            RoleSL roleSL=new RoleSL(roleBL);
//            return  new Result<>(roleSL);
//        }catch (Exception e){
//            return  new Result<>(e.getMessage());
//        }
//    }
    public Result<BranchSL> DeleteBranch(String branch){
        try {
            BranchBL branchBL=branchFacade.DeleteBranch(branch);
            BranchSL branchSL=new BranchSL(branchBL);
            return  new Result<>(branchSL);
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }



}
