package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import DomainLayer.Worker.Worker;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.util.Date;
import java.util.List;

public class AddInlay {
    private BackendController controller=BackendController.getInstance();
    public AddInlay(){

    }
    public WorkerModel AddInlay(Date date, ShiftBL.shiftType whichShift, String id){
        try {
            WorkerModel workerModel=controller.addInlay(date, whichShift, id);
            return workerModel;
        }catch (Exception e){
            return  null;
        }
    }
    public List<WorkerModel> getAllTheWorkers(){
        try {
            List<WorkerModel> workerModels=controller.seeWorkersDetails();
            return workerModels;
        }catch (Exception e){
            return null;
        }
    }
}
