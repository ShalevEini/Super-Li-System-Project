package Ui.ViewModel.HRScreenViewModel;

import PresentationLayer.WorkerMoudle.AuthorityModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;

import java.util.List;

public class MenuScreenHRViewModel {
    private String id;
    private BackendController controller;
    private String error;
    public MenuScreenHRViewModel(String id) {
        this.id = id;
        this.controller=BackendController.getInstance();
        this.error = "error";
    }
    public WorkerModel logout(){
        try {
            WorkerModel workerModel=controller.logout(id);
            return workerModel;
        }catch (Exception e){
            this.error=e.getMessage();
            return null;
        }
    }
    public List<WorkerModel> SeeWorkerDetails() {
        try {
            List<WorkerModel> workerModels=controller.seeWorkersDetails();
            return workerModels;
        }catch (Exception e) {
            return null;
        }
    }


}
