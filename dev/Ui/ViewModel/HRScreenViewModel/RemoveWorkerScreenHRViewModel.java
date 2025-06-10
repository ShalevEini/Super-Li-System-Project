package Ui.ViewModel.HRScreenViewModel;

import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;

import java.util.List;

public class RemoveWorkerScreenHRViewModel {
    private BackendController controller;
    public RemoveWorkerScreenHRViewModel(){
        this.controller=BackendController.getInstance();
    }
    public WorkerModel FireWorker(String id){
        try{
            WorkerModel workerModel=controller.removeWorker(id);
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
}
