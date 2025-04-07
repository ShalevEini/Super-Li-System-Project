package PresentationLayer;

import DomainLayer.Authority;
import Service.*;

import java.util.ArrayList;
import java.util.List;

public class BackendController {
     private ServiceFactory serviceFactory;
    public BackendController() {
        serviceFactory = new ServiceFactory();
    }
    public AuthorityModel getAuthority(AuthoritySL authority){
        switch (authority) {
            case HR :
                return  AuthorityModel.HR;
            case ShiftManager:
                return AuthorityModel.ShiftManager;
            default:
                return  AuthorityModel.Worker;
        }
    }
    public WorkerModel addWorker(String id, String name, String branch, String bank_Name, String bank_Branch,
                                      String bank_Number, double salary, String terms_of_employment, List<String> roles, String password){
        Result<WorkerSL> result=serviceFactory.getWorkerService().addWorker(id, name, branch, bank_Name, bank_Branch, bank_Number, salary, terms_of_employment, roles, password);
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
    public WorkerModel addWorkerRole(String role, String workerID){
        Result<WorkerSL> result=serviceFactory.getWorkerService().addWorkerRole(role, workerID);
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
    public void CreateData(){
        serviceFactory.getWorkerService().CreateExapmle();
    }
    }
