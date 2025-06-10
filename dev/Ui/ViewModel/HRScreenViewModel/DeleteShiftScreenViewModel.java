package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Service.ServiceFactory;

import java.util.Date;

public class DeleteShiftScreenViewModel {
    private BackendController controller;
    public DeleteShiftScreenViewModel(){
        this.controller=BackendController.getInstance();
    }
    public ShiftModel DeleteShift(Date date, ShiftBL.shiftType whichShift, String branch){
        try {
            ShiftModel shiftModel=controller.deleteShift(date, whichShift, branch);
            return shiftModel;
        }catch (Exception e){
            return null;
        }
    }
}
