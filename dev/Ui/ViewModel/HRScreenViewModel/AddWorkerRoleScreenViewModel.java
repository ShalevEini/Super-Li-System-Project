package Ui.ViewModel.HRScreenViewModel;

import General.LicenseType;
import PresentationLayer.WorkerMoudle.BackendController;

import PresentationLayer.WorkerMoudle.WorkerModel;


import java.util.ArrayList;
import java.util.List;

public class AddWorkerRoleScreenViewModel {
    private BackendController controller;
    public AddWorkerRoleScreenViewModel(){
        this.controller=BackendController.getInstance();

    }
    public WorkerModel AddWorkerRole(String id, String role, List<LicenseType> list){
        try {
            if(role.equals("Transport worker")){
                if(list.isEmpty()){
                    throw new RuntimeException("");
                }
            }
            WorkerModel workerModel=controller.addWorkerRole(role, id, list);
            return workerModel;
        }catch (Exception e){
            return null;
        }
    }
    public List<WorkerModel> getAllTheWorker(){
        try {
            return controller.seeWorkersDetails();
        }catch (Exception e){
            return null;
        }
    }
    public List<String> getAllTheRoles(String id){
        try {
            List<String> roles=controller.getAllTheRoles();
            List<String> list=controller.getAllTheWorkersRoles(id);
            List<String> WorkerNotRoles=new ArrayList<>();
            for(String role:roles){
                boolean isExist=false;
                for(String WorkerRole:list){
                    if(WorkerRole.equals(role))
                    {
                        isExist=true;
                    }
                }
                if(!isExist){
                    WorkerNotRoles.add(role);
                }
            }
            return WorkerNotRoles;
        }catch (Exception e){
            return null;
        }
    }

}
