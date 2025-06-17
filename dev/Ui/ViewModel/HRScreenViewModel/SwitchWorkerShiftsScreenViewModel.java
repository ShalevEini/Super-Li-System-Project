package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;

import java.util.Date;
import java.util.List;

public class SwitchWorkerShiftsScreenViewModel {
    private BackendController controller;
    public SwitchWorkerShiftsScreenViewModel(){
        this.controller=BackendController.getInstance();
    }
    public List<WorkerModel> SwitchWorkerShifts(Date date1, ShiftBL.shiftType whichShift1,
                                                Date date2, ShiftBL.shiftType whichShift2 ,String id1, String id2)
    {
        try {
           BranchModel branch1=  controller.getWorkerBranch(id1);
           BranchModel branch2=  controller.getWorkerBranch(id2);
           List<WorkerModel> workerModels=controller.SwitchWorker(date1, whichShift1, branch1.getBranchName()
                    , date2, whichShift2, branch2.getBranchName(), id1, id2);
            return workerModels;
        }catch (Exception e){
            return  null;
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
