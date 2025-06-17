package Ui.ViewModel.HRScreenViewModel;

import General.LicenseType;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;

import java.util.List;

public class AddWorkerScreenHRViewModel {
    private BackendController controller;
    public AddWorkerScreenHRViewModel() {
        this.controller=BackendController.getInstance();
    }
    public WorkerModel AddWorker(String id, String name, String branch, String bank_Name, String bank_Branch,
                                 String bank_Number, double salary, String terms_of_employment, List<String> roles, String password, List<LicenseType> list){
        try {
            if(roles.contains("Transport worker")){
                if(list.isEmpty()){
                    throw new RuntimeException("");
                }
            }
            WorkerModel  workerModel=controller.addWorker(id, name, branch, bank_Name
                    , bank_Branch, bank_Number, salary, terms_of_employment, roles, password, list);
            return workerModel;
        }catch (Exception e){
            return  null;
        }
    }
    public List<RoleModel> getAllTheRoles(){
        try {
            List<RoleModel> roleModels=controller.getAllRoles();
            return roleModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<BranchModel> getAllTheBranches(){
        try {
            return controller.getAllBranches();
        }catch (Exception e){
            return null;
        }
    }
}
