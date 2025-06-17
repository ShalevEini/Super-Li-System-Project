package Ui.ViewModel.HRScreenViewModel;

import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;

import java.util.List;

public class WhichShiftScreenViewModel {
    private BackendController controller;
    public WhichShiftScreenViewModel() {
        controller=BackendController.getInstance();
    }
    public List<BranchModel> getBranches() {
        try {
            return controller.getAllBranches();
        }catch (Exception e){
            return null;
        }
    }
}
