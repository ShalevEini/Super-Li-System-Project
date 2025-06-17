package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Service.ServiceFactory;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class ViewDetailsScreensViewModel {
    private BackendController controller;
    public ViewDetailsScreensViewModel(){
        this.controller=BackendController.getInstance();
    }
    public ShiftModel ViewShiftHR(Date date, ShiftBL.shiftType type, String branch){
        try {
            ShiftModel shiftModel=controller.ViewShiftHR(date, type, branch);
            return shiftModel;
        }catch (Exception e){
            return null;
        }
    }
    public Map<BranchModel,List<ShiftModel>> getAllShifts(){
        try {
            Map<BranchModel,List<ShiftModel>> shiftModels=controller.getAllShifts();
            return shiftModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<BranchModel> getAllBranches(){
        try {
            List<BranchModel> branchModels=controller.getAllBranches();
            return branchModels;
        }catch (Exception e){
            return  null;
        }
    }
    public List<RoleModel> getAllRoles(){
        try {
            List<RoleModel> roleModels=controller.getAllRoles();
            return roleModels;
        }catch (Exception e){
            return  null;
        }
    }
}
