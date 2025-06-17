package Ui.ViewModel.HRScreenViewModel;

import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.RoleModel;
import Service.ServiceFactory;
import Ui.Views.HRScreens.AddWorkerRoleScreenView;

public class AddRoleScreenViewModel {
    public BackendController controller;
    public AddRoleScreenViewModel(){
        this.controller=BackendController.getInstance();
    }
    public RoleModel addRole(String role){
        try {
            RoleModel roleModel=controller.addRole(role);
            return roleModel;
        }catch (Exception e){
            return null;
        }
    }
}
