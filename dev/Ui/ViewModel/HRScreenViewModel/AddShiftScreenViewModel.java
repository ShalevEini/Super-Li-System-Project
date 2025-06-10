package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Service.ServiceFactory;

import java.util.Date;
import java.util.Dictionary;
import java.util.List;

public class AddShiftScreenViewModel {
    private BackendController controller;
    public AddShiftScreenViewModel(){
        this.controller=BackendController.getInstance();
    }
    public List<RoleModel> getAllTheRoles(){
        try {
            List<RoleModel> roleModels=controller.getAllRoles();
            return roleModels;
        }catch (Exception e){
            return  null;
        }
    }
    public ShiftModel addShift(Date date, ShiftBL.shiftType whichShift, String branch, Dictionary<String, Integer> howMuchWorkerYouNeed, double HowMuchTimeTheShift){
        try {
            ShiftModel shiftModel=controller.addShift(date,whichShift,branch,howMuchWorkerYouNeed,HowMuchTimeTheShift);
            return  shiftModel;
        }catch (Exception e){
            return null;
        }
    }
}
